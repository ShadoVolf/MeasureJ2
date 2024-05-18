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
   private final int N;
   private final FiltrPH filtr;
   private double delay;
   private int power;
   private double precision;
   private double avg;
   private HashMap data;
   
   public Spc_Scan_Options(Freq center, Freq Span, int Point, FiltrPH F_PH){
    CenterFreq = center;
    SpanFreq =  Span;
    StartFreq = new Freq(CenterFreq.getFreq()-SpanFreq.getFreq()/2);
    EndFreq = new Freq(CenterFreq.getFreq()+SpanFreq.getFreq()/2);
    N = Point;
    filtr = F_PH;
    data = new HashMap();    
    data.put("Start", StartFreq.getFreq_Str());
    data.put("End", EndFreq.getFreq_Str());
    data.put("Center", CenterFreq.getFreq_Str());
    data.put("Span", SpanFreq.getFreq_Str());
    data.put("Point", String.valueOf(N));
    data.put("Filtr", String.valueOf(filtr.getValue()));
    data.put("Delay", String.valueOf(delay/1000));
    data.put("Power", String.valueOf(power));
    //data.put("Precision", precision);
    //data.put("Avg", avg);
    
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
    
   
}
