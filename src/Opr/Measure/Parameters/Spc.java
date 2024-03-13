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
    private boolean Cn;
    private double Cn_Value;
    private double Power;
    
    /**
     * Конструктор класса для входящих данных типа HashMap
     * @param data 
     */
    public Spc(Map data){
        Nominal = new Freq(Double.parseDouble(data.get("Nominal").toString()));
        Span = new Freq(Double.parseDouble(data.get("Span").toString()));
        Precision = new Freq(Double.parseDouble(data.get("Precision").toString()));
        Span.setNominal(data.get("Nominal").toString());
        Precision.setNominal(data.get("Nominal").toString());
        
        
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
    
}
