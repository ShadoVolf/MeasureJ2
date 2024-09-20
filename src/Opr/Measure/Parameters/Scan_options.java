/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Opr.Measure.Parameters;

import java.util.HashMap;
import java.util.Map;

/**
 * Класс с настройками для метода измерений
 * @author dima
 */
public class Scan_options {
    private Freq Span;
    private Freq Precision;
    private int Point;
    private FiltrPH Filtr;
    private double Delay;
    private final String Type;
    private final Freq Nominal;
    
    
    public Scan_options(String type, Map Data){
        Type = type;
        if (Data.containsKey("Nominal")){
            Nominal = new Freq(Data.get("Nominal").toString(),"Гц");
        }
        else {
            Nominal = new Freq("10000000","Гц");
        }
       for (Object key: Data.keySet()){
           if (key.toString().contains(Type)){
               
               if (key.toString().contains("Span")){
                   Span = new Freq();
                   Span.setNominal(Nominal.getFreq());
                   Span.setFreq(Data.get(key).toString(),"Гц");
                   
               }
               else if(key.toString().contains("Filtr")){
                   Filtr = new FiltrPH(Data.get(key).toString());
                   
               }
               else if(key.toString().contains("Delay")){
                   Delay = Double.parseDouble(Data.get(key).toString());
                   
               }
               else if (key.toString().contains("Point")){
                   Point =  Integer.parseInt(Data.get(key).toString());
               }
               else if (key.toString().contains("Precision")){
                   Precision = new Freq(); 
                   Precision.setNominal(Nominal.getFreq());
                   Precision .setFreq(Data.get(key).toString(),"10E-6");
               }
           }
       }
        
        
    }
    
    
    public Freq getSpan(){
        return Span;
    }
    
    public Freq getPrecision(){
        return Precision;
    }
    public int getPoint(){
        return Point;
    }
    public double getDelay(){
        return Delay;
    }
    public FiltrPH getFiltr(){
        return Filtr;
    }
    
    
    public void setSpan(Freq value){
        Span = value;
    }
    public void setPrecision(Freq value){
        Precision = value;
    }
    public void setPoint(int value){
        Point =  value;
    }
    public void setDelay(double value){
        Delay =  value;
    }
    public void setFiltr(String value){
        Filtr =  new FiltrPH(value);
    }
            
   /**
    * Преобразование в коллекцию
    * @return 
    */
    public HashMap toHashMap(){
        HashMap result  = new HashMap();
        result.put(Type+"_Span", Span.getFreq_Str());
        result.put(Type+"_Precision", Precision.getFreq("10E-6"));
        result.put(Type+"_Filtr", Filtr.getString());
        result.put(Type+"_Point", String.valueOf(Point));
        result.put(Type+"_Delay", String.valueOf(Delay));
        
        return result;
    }
    
}
