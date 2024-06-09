/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Opr.Measure.Parameters;


import measurej2.Utils.DB.Read;

/**
 *
 * @author dima
 */
public class Power_adapter {
    private double Power_DBM;
    
    //Конструктор для ввода данных мощности на резонаторе
    public Power_adapter(String power, String R1, String Adapter_Serial){
        setPower(power,R1,Adapter_Serial);
        
    }
    // Конструктор для ввода данных в Дбм
    public Power_adapter(String powerDbm){
        Power_DBM = Double.parseDouble(powerDbm);
        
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
        double pow = Double.parseDouble(power);
        double r = Double.parseDouble(R1);
        double attn = Double.parseDouble(get_Adapter_attenuation(Adapter_Serial));
        double V_out = Math.sqrt(pow*10E-6*r); // Расчитываем выходное напряжение
        double P_out = 10*Math.log10((Math.pow(V_out, 2)*1000)/50);
        Power_DBM = P_out + attn/2;
    }  
    
    
    
}
