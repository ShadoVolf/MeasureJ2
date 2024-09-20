/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Opr.Measure.Parameters;


import Equipment.NetworkAnalyzer.VNA_Options;
import java.util.ArrayList;
import java.util.HashMap;
import measurej2.Utils.DB.Read;
import measurej2.Utils.Utility;

/**
 *
 * @author dima
 */
public class Power_adapter {
    private  double Power_DBM;
    private String Power_Unit;
    private double Power_R;
    private double Power_UW;
    
    //Конструктор для ввода данных мощности на резонаторе
    public Power_adapter(String power, String R1, String Adapter_Serial){
        PowerToDBM(power,R1,Adapter_Serial);
        Power_Unit="мкВт";
        
    }
    // Конструктор для ввода данных в Дбм
    public Power_adapter(String powerDbm){
        Power_DBM = Double.parseDouble(powerDbm);
        Power_Unit="дБм";
        Power_R =0;
        Power_UW= 0;
    }
    //Универсальный конструктор
    public Power_adapter(String Value, String Type){
        ArrayList temp;
        Power_R = 0;
        Power_UW= 0;
        switch (Type) {
            case "dbm" -> {//Если мощность задана в Дбм
                Power_DBM = Double.parseDouble(Value);
                Power_Unit="дБм";
                
            }
            case "uw" -> {
                //Если мощщность задана в мквт
                temp = Utility.getListFromString(Value, ","); //Разделяем строку на значения
                if (!temp.isEmpty()){
                    VNA_Options Options =  new VNA_Options();
                    HashMap op = Options.ReadOptions();//Получаем опции измерительной установки
                    if (op.containsKey("PRC_Serial")){
                        PowerToDBM(temp.get(0).toString(),temp.get(1).toString(),op.get("PRC_Serial").toString());
                        Power_Unit="мкВт";
                    }
                }
            }
            case "Select" -> {
                if (Value.contains(",")){
                    temp = Utility.getListFromString(Value, ","); //Разделяем строку на значения
                    if (!temp.isEmpty()){
                        VNA_Options Options =  new VNA_Options();
                        HashMap op = Options.ReadOptions();//Получаем опции измерительной установки
                        if (op.containsKey("PRC_Serial")){
                            PowerToDBM(temp.get(0).toString(),temp.get(1).toString(),op.get("PRC_Serial").toString());
                            Power_Unit="мкВт";
                        }
                    }
                }
                else {
                    Power_DBM = Double.parseDouble(Value);
                    
                    Power_Unit="дБм";
                }
            }
            default -> {
                 if (Value.contains(",")){
                    temp = Utility.getListFromString(Value, ","); //Разделяем строку на значения
                    if (!temp.isEmpty()){
                        VNA_Options Options =  new VNA_Options();
                        HashMap op = Options.ReadOptions();//Получаем опции измерительной установки
                        if (op.containsKey("PRC_Serial")){
                            PowerToDBM(temp.get(0).toString(),temp.get(1).toString(),op.get("PRC_Serial").toString());
                            Power_Unit="мкВт";
                        }
                    }
                }
                else {
                    Power_DBM = Double.parseDouble(Value);
                    Power_Unit="дБм";
                }
            }
        }
    }
    /**
     * Возвращает данные об ослабление четырехполюсника по его серийному номеру
     * @param Serial
     * @return 
     */
    private String get_Adapter_attenuation(String Serial){
       String result;
         Read re = new Read("vna_prs");
          result =  re.Read(Serial, "Serial", "Adb");    
       return result;
    }
    /**
     * Возвращает мощность в Дбм
     * @return 
     */
    public double getDbm(){
        return Power_DBM; 
    }
    public double getUW(){
        return Power_UW; 
    }
    /**
     * Возвращает единицы измерения мощности
     * @return 
     */
    public String getPowerUnit(){
        return Power_Unit;
    }
    /**
     * Возвращает значения сопротивления схемы для расчета мощности
     * @return 
     */
    public String getPower_R(){
        
        return String.valueOf(Power_R);
    }
    
    /**
     * Установить значение мощности в дБм
     * @param value 
     */
    public void setDbm(String value){
       Power_DBM = Double.parseDouble(value); 
    }
    /**
     * Установить значение мощности в мкВт
     * @param power  мощность в мквт
     * @param R1 - сопротивление резонатора
     * @param Adapter_Serial  - серийный номер четырехполюсника
     */
    public  void setPower(String power, String R1, String Adapter_Serial){
        Power_DBM = PowerToDBM(power, R1,  Adapter_Serial);
    }  
    /**
     * Возвращает значение мощности в мквт для сопротивления R1
     * @param R1
     * @return 
     */
    public double getPower_UW(String R1){
        
         VNA_Options Options =  new VNA_Options();
         HashMap op = Options.ReadOptions();//Получаем опции измерительной установки
         if (op.containsKey("PRC_Serial")){
             Power_UW = PowerToUw(R1,op.get("PRC_Serial").toString());
                            
             }
        return Power_UW;
    }
    /**
     * Преообразовывает значение мощности в мкВТ в Дбм
     * @param power
     * @param R1
     * @param Adapter_Serial
     * @return 
     */
    private double PowerToDBM(String power, String R1, String Adapter_Serial){
        double pow = Double.parseDouble(power);
        double r = Double.parseDouble(R1);
        Power_R = r;
        Power_UW = pow;
        double attn = Double.parseDouble(get_Adapter_attenuation(Adapter_Serial));
        double V_out = Math.sqrt(pow*10E-6*r); // Расчитываем выходное напряжение
        double P_out = 10*Math.log10((Math.pow(V_out, 2)*1000)/50);
        return  P_out + attn/2;
    }
    /**
     * Преобразовывает значение имеющегося уровня мощности в Дбм в мощность в МкВт
     * @param R1
     * @param Adapter_Serial
     * @return 
     */
    private double PowerToUw(String R1, String Adapter_Serial){
        double result;
        double r = Double.parseDouble(R1);
        double attn = Double.parseDouble(get_Adapter_attenuation(Adapter_Serial));
        double P_out = (Power_DBM-attn/2)/20;
        double V_out = Math.sqrt(r/1000)*Math.pow(10, P_out);
        result  = Math.pow(V_out, 2)/r;
        return result;
    }
    
}
