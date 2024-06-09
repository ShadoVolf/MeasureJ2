/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Opr.Measure.Parameters;

import java.util.HashMap;

/**
 *
 * @author dima
 */
public class Spc_Scan_Options {
   private final Freq StartFreq;
   private final Freq EndFreq;
   private final Freq CenterFreq;
   private final Freq SpanFreq;
   private final Freq Precision;
   private final int N;
   private final FiltrPH filtr;
   private double delay;
   private Power_adapter  power;
   private boolean  smooth;
   private double Smooth_apperture;
   private final HashMap data;
   /**
    * Упрощенный конструктор 
    * @param center
    * @param Span
    * @param Point
    * @param F_PH
    * @param Power 
    */
   public Spc_Scan_Options(Freq center, Freq Span, int Point, FiltrPH F_PH, Power_adapter Power){
    CenterFreq = center;
    SpanFreq =  Span;
    StartFreq = new Freq(CenterFreq.getFreq()-SpanFreq.getFreq()/2);
    EndFreq = new Freq(CenterFreq.getFreq()+SpanFreq.getFreq()/2);
    N = Point;
    filtr = F_PH;
    power = Power;
    double Pr =(Span.getFreq()/N)/CenterFreq.getFreq("МГц");
    Precision = new Freq(Pr, "10E-6");
    data = new HashMap();    
    addToMap();
   }
   
    public Spc_Scan_Options(Freq center, Freq Span, Freq precision, FiltrPH F_PH, Power_adapter Power){
    CenterFreq = center;
    SpanFreq =  Span;
    StartFreq = new Freq(CenterFreq.getFreq()-SpanFreq.getFreq()/2);
    EndFreq = new Freq(CenterFreq.getFreq()+SpanFreq.getFreq()/2);
    Precision = precision;
    N = (int) (Math.round(Span.getFreq()/precision.getFreq())+1);
    filtr = F_PH;
    power = Power;
    data = new HashMap();    
    addToMap();
   }
   /**
    * Полный конструктор
    * @param center
    * @param Span
    * @param Point
    * @param F_PH
    * @param Power
    * @param Delay
    * @param Smooth
    * @param Apperture 
    */
   public Spc_Scan_Options(Freq center, Freq Span, int Point, FiltrPH F_PH, Power_adapter Power, double Delay, boolean Smooth, double Apperture){
    CenterFreq = center;
    SpanFreq =  Span;
    StartFreq = new Freq(CenterFreq.getFreq()-SpanFreq.getFreq()/2);
    EndFreq = new Freq(CenterFreq.getFreq()+SpanFreq.getFreq()/2);
    N = Point;
    filtr = F_PH;
    power = Power;
    delay = Delay;
    smooth = Smooth;
    Smooth_apperture = Apperture;
    double Pr =(Span.getFreq()/N)/CenterFreq.getFreq("МГц");
    Precision = new Freq(Pr, "10E-6");
    data = new HashMap(); 
    addToMap();
   setSmooth(smooth,Smooth_apperture);
   } 
   
 /**
  * Добавляет данные в исходящий HashMap
  */  
   private void addToMap(){  
    data.put("Start", StartFreq.getFreq_Str());
    data.put("End", EndFreq.getFreq_Str());
    data.put("Center", CenterFreq.getFreq_Str());
    data.put("Span", SpanFreq.getFreq_Str());
    data.put("Point", String.valueOf(N));
    data.put("Filtr", String.valueOf(filtr.getValue()));
    data.put("Delay", String.valueOf(delay/1000));
    data.put("Power", String.valueOf(power.getDbm()));
    data.put("Smooth", "OFF");  
    data.put("Appperture", "1"); 
    data.put("Precision", Precision); 
   }
  /**
   * Установка значения сглаживания
   * @param value
   * @param App 
   */ 
   private void setSmooth(boolean value, double App){
       if (value){
         data.put("Smooth", "ON");  
         data.put("Appperture", String.valueOf(App));  
       }
       else {
           data.put("Smooth", "OFF"); 
       }
   }
   
   
   /**
    * Возвращает значение заданного параметра
    * @param par
    * @return 
    */
   public String getValue(String par){
       String result;
       result= data.get(par).toString();
       return result;
       
   }
  /**
   * 
   * @return Возвращает список параметров для получения данных
   */ 
   public static String[] getParameters(){
       String[] result = new String[5];
       result[0] = "MLOG";
       result[1] = "MLIN";
       result[2] = "PHAS";
       result[3] = "REAL";
       result[4] = "IMAG";
       
       return result;
   }
    
   
}
