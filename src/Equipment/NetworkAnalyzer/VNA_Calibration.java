/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Equipment.NetworkAnalyzer;

import Equipment.NetworkAnalyzer.VNA.VNA_Socket;
import Opr.Measure.Parameters.FiltrPH;
import Opr.Measure.Parameters.Freq;
import Opr.Measure.Parameters.Spc_Scan_Options;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.swing.SwingWorker;
import measurej2.Utils.Utility;

/**
 * Класс содержит методы для проведения различных калибровок анализатора цепей.
 * @author dima
 */
public class VNA_Calibration extends SwingWorker<List, Integer>{
  
    private final ArrayList Cal_Step; 
    private final HashMap Data;
    
    public VNA_Calibration(int Step, Freq start, Freq end, int filtr, int point){
        Cal_Step = createStep(Step,start, end);
        Data = new HashMap();
        Data.put("Filtr", filtr);
        Data.put("Point", point);
        Data.put("Delay", "10");
        Data.put("Power", "-10");
    }
    /**
     * Упрощеннный конструктор с загрузкой парамтеров калибтровки из файла конфигурации
     */
    public VNA_Calibration(){
        VNA_Options vna_op = new VNA_Options();
        HashMap options = vna_op.ReadOptions();
        int Step;
        Freq start;
        Freq end;
        int filtr;
        int point;
        if (options.containsKey("Call_Step_Freq")){ //Шаг калибровки
            Step = Integer.parseInt(options.get("Call_Step_Freq").toString());
        }
        else {
            Step = 10;
        }
        if (options.containsKey("Call_Point")){ // Количество точек калибровки
            point = Integer.parseInt(options.get("Call_Point").toString());
        }
        else {
            point = 1000;
        }
        if (options.containsKey("Call_Start_Freq")){ //Начальная частота калибровки
            start = new Freq(options.get("Call_Start_Freq").toString(),"Гц");
        }
        else {
            start = new Freq("1000000","Гц");
        }
        if (options.containsKey("Call_End_Freq")){ // Конеечная частота калибровки
            end = new Freq(options.get("Call_End_Freq").toString(),"Гц");
        }
        else {
            end = new Freq("150000000","Гц");
        }
        if (options.containsKey("Filtr_PH")){ //Фильтр ПЧ для калибровки
            FiltrPH temp = new FiltrPH(options.get("Filtr_PH").toString());
            filtr = temp.getValue();
        }
        else {
            filtr = 50;
        }
        Cal_Step = createStep(Step,start, end);
        Data = new HashMap();
        Data.put("Filtr", filtr);
        Data.put("Point", point);
        Data.put("Delay", "10");
        Data.put("Power", "-10");
    }
  /**
   * Возвращает количество полос калибровки
   * @return 
   */
   public int getStepNumber(){
       return Cal_Step.size();
   } 
/**
 * формирует список шагов для калибровки от начальной до конечной частоты с шагом Step минимальная частота 1 Мгц максималоьная частота 200 Мгц
 * @param Step  шаг в Мгц
 * @param Start - начальная частота 
 * @param End конечная частота 
 * @return Список List c HashMap (Start/End/File)
 */    
 private ArrayList createStep(int Step, Freq Start, Freq End){
     ArrayList result = new ArrayList();
     if (Start.getFreq()<1000000){ //Если значение начальной частоты меньше 1Мгц устаналиваем начало на 1 МГц
         Start.setFreq(1000000);
     }
     if (End.getFreq()>200000000){ //Если значение конечной частоты больше 200Мгц устаналиваем начало на 200 МГц
         End.setFreq(200000000);
     }
     double temp_freq = Start.getFreq();
     int count=1;
     while (temp_freq < End.getFreq()){
         HashMap temp_str = new HashMap();
         temp_str.put("Start", temp_freq - 0.2 * temp_freq);
         temp_freq = temp_freq + Step * 1000000;
         temp_str.put("End", temp_freq + 0.2 * temp_freq);
         temp_str.put("File", "Short_"+String.valueOf(count));
         count++;
         result.add(temp_str);
     }
     
     return result;
 }   
  /**
   * Выолняет калибровку по всему заданному интервалу с перемычкой результаты сохраняются в файл.
   * @return 
   */
 public List Callibration_Short(){
     List log =  new ArrayList();
     Iterator it = Cal_Step.iterator();
     VNA_Socket vna_s =  new VNA_Socket(); // Подключаем анализатор цепей
     log.add("Подключение к анализатору цепей... "+Utility.getDateStamp());
     log.add(vna_s.getType());
     setProgress(0);
     int count=0;
     while(it.hasNext()){ // цикл по всем частотным отрезкам
         HashMap temp = (HashMap)it.next();
         Data.put("Start", temp.get("Start").toString()); //задаем границы отрезков
         Data.put("End", temp.get("End").toString());
         Spc_Scan_Options options = new Spc_Scan_Options(Data); // Создаем набор параметров для сканирования
         log.add("Установленные параметры");
         log.add("Частоты от "+temp.get("Start").toString()+" до "+temp.get("End").toString()+" Гц");
         log.add("Фильтр ПЧ "+Data.get("Filtr").toString()+" Гц");
         log.add("Число точек "+Data.get("Point").toString());
         log.add("Мощность "+Data.get("Power").toString()+" дБм");
         vna_s.Callibrate(options, "C:\\TRVNA\\State", temp.get("File").toString());
         count++;
         setProgress(count);
     }
     
     return log;
 }

    @Override
    protected List doInBackground() throws Exception {
        
        return Callibration_Short();
        
    }
     @Override
      protected void done() {
               
     }
      /**
       * Загрузка файла калибровки в зависимотси от требуемой частоты и полосы
       * @param Center - центральная частота
       * @param Span- полоса
       * @return 
       */
  public List Load_Callibration(Freq Center, Freq Span){
      ArrayList log = new ArrayList();
      VNA_Socket vna_s =  new VNA_Socket(); // Подключаем анализатор цепей
      log.add("Подключение к анализатору цепей... "+Utility.getDateStamp());
      log.add(vna_s.getType());
      double start_freq = Center.getFreq() - Span.getFreq();
      double end_freq = Center.getFreq() + Span.getFreq();
      log.add("Полоса частот "+String.valueOf(start_freq)+"..."+String.valueOf(end_freq));
      for (Object key:Cal_Step){
          HashMap temp = (HashMap)key;
          if (Double.parseDouble(temp.get("Start").toString())<start_freq & Double.parseDouble(temp.get("End").toString())>end_freq){
              vna_s.LoadCallibration("C:\\TRVNA\\State\\"+temp.get("File").toString()+ ".cal");
              log.add("Загружен файл калибровки "+"C:\\TRVNA\\State\\"+temp.get("File").toString()+ ".cal");
              log.add("Полоса калибровки "+temp.get("Start").toString()+"..."+temp.get("End").toString());
          }
      }
      return log;
  }            
}
