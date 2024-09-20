/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Equipment.NetworkAnalyzer;

import Opr.Measure.Parameters.Freq;
import Opr.Measure.Parameters.Power_adapter;
import Opr.Measure.Parameters.Scan_options;
import java.util.HashMap;


/**
 * Класс для проведения измерений Указанным методом
 * @author dima
 */
/*
public class Measure {
   // private String Type; // Метод измерения
    private final HashMap scan_data;
    
    public Measure(String type, Scan_options data, Freq Nominal, Power_adapter power){
        Type = type;
        scan_data = data.toHashMap();
        scan_data.put("Power", String.valueOf(power.getDbm()));
        scan_data.put("Center", Nominal.getFreq_Str());
    }
    
     * Запускает измерения
     * @return 
     
    public HashMap Run(){
        HashMap result = new HashMap();
        
        
        
        return result;
    }
    
    private HashMap Search(){
        HashMap out = new HashMap();
        ArrayList log = new ArrayList();
        Freq result = new Freq();
        VNA_Socket vna_s =  new VNA_Socket(); // Подключаем анализатор цепей
        log.add("Подключение к анализатору цепей... "+Utility.getDateStamp());
        VNA_Options vna_op =  new VNA_Options();
        HashMap vn_options_data = vna_op.ReadOptions();//Загружаем настройки прибора
        VNA_Calibration cal =  new VNA_Calibration(); //Загружаем калибровку
        Spc_Scan_Options spc =  new Spc_Scan_Options(scan_data);
        log.addAll(cal.Load_Callibration(result, result));
        HashMap temp = vna_s.Measure(Spc_Scan_Options.getParameters(), spc);
        log.addAll((ArrayList)temp.get("LOG")); //Добавление лога в общий
        
        
        
        
        return out;
    }
}
*/