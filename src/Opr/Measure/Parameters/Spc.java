/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Opr.Measure.Parameters;

import java.util.Map;

/**
 *
 * @author dima
 */
public class Spc {
    private Freq Nominal;
    private Freq Span;
    private Freq Precision;
    private Cn_Load Cn;
    private Power_adapter Power;
    private String Measure_Type;
    private boolean Search;
    private Scan_options Search_data;
    
    /**
     * Конструктор класса для входящих данных типа HashMap
     * @param data 
     */
    public Spc(Map data){
      if (!data.isEmpty()){  
        if (data.containsKey("Nominal")){ //Добавляем номинальную частоту
            Nominal = new Freq(data.get("Nominal").toString(), "Гц");
        }
        else {
            Nominal = new Freq(0);
        }
        if (data.containsKey("Span")){ //Добавляем полосу сканирования
          Span = new Freq(data.get("Span").toString(),"Гц"); 
          Span.setNominal(data.get("Nominal").toString());
        }
        else {
            Span =  new Freq(0);
        }
        if (data.containsKey("Precision")){ //Добавляем точность измерения
            Precision = new Freq(); 
            Precision.setNominal(data.get("Nominal").toString());
            Precision .setFreq(data.get("Precision").toString(),"10E-6"); 
        }
        else {
            Precision = new Freq(); 
            Precision.setNominal(data.get("Nominal").toString());
            Precision.setFreq("0.1", "10E-6");
        }
        
        if (data.containsKey("Power")){//Добавляем мощность измерения
            Power = new Power_adapter(data.get("Power").toString(),"Select");
        }
        else {
           Power = new Power_adapter("100,50","Select"); 
        }
        
        if (data.containsKey("Cn_Value")){//Нагрузочная емкость
            Cn = new Cn_Load(data.get("Cn_Value").toString());
    
        }
        if (data.containsKey("Measure_Type")){ //Режим измерения
            Measure_Type = data.get("Measure_Type").toString();
        }
        else {
           Measure_Type = "Последовательный резонанс"; 
        }
        if (data.containsKey("Search")){  //Включениея режима предварительного поиска  
            Search = data.get("Search").toString().equals("ON");
    
        }
        else {
            Search = false;
        }
        Search_data = new Scan_options("Search",data);
      
        
      } 
    }
    
    /**
     * Возвращает номинальную частоту резонатора
     * @return 
     */
    public Freq getNominal(){
        return Nominal;
    }
    /**
     * Возвращает полосу поиска резонатора
     * @return 
     */
    public Freq getSpan(){
        return Span;
    }
    /**
     * Возвращает занчение точности измерений
     * @return 
     */
    public Freq getPrecision(){
        return Precision;
    }
    /**
     * Возвращает можность измерения
     * @return 
     */
    public Power_adapter getPower(){
        return Power;
    }
    /**
     * Возвращает значение нагрузочной емкоси
     * @return 
     */
    public Cn_Load getCn(){
        return Cn;
    }
    /**
     * Возвращает тип измерения
     * @return 
     */
    public String getMeasureType(){
        return Measure_Type;
    }
    /**
     * Возвращает статус предварительног поиска On/OFF
     * @return 
     */
    public boolean getSearchState(){
        return Search;
    }
    /**
     * Возвращает значения парметров сканирвоание в видк Scan_options для заданного метода
     * @param Type
     * @return 
     */
    public Scan_options getScanData(String Type){
        switch (Type){
            case ("Search") -> {
             return Search_data;   
            }
            default -> {
                return null;
            }
            
        }
    }
  /**
   * Устанавливает значение опций сканирования
   * @param type
   * @param data 
   */  
   public void setScanOptions(String type, Scan_options data){
       switch (type){
           case ("Search")->{
               Search_data = data;
           }
       }
   } 
    
}
