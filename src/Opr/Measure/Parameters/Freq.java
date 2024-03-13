/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Opr.Measure.Parameters;

import java.math.BigDecimal;
import measurej2.Utils.Utils;

/**
 * Класс типа данных для частоты резонатора
 * @author dima
 */
public  class Freq {
    
    private double freq; // Значение частоты в Гц
    private double nominal; // Номинальная частота
 /**
  * Создание пустой переменной
  */
  public Freq(){
      freq = 0;
      nominal = 0;
  }  
  /**
   * Конструктор для значений частоты в ГЦ
   * @param value 
   */  
  public Freq(double value){
     freq = value; 
           
  } 
  /**
   * Конструктор частоты
   * @param value
   * @param size 
   */
  public Freq(double value, String size){
    
     freq = freq_Select(value, size);         
      
  }
  /**
   * Конструктор частоты
   * @param value
   * @param size 
   */
  public Freq(String value, String size){
     
     freq = freq_Select(Utils.convertToDouble(value, 0), size);         
      
  } 
  /**
   * Конструктор частоты в ppm
   * @param value
   * @param size
   * @param Nominal 
   */
  public Freq(String value, String size, String Nominal){
     nominal = Utils.convertToDouble(Nominal, 0);
     freq = freq_Select(Utils.convertToDouble(value, 0), size);         
      
  } 
    
/**
 * Расчет частоты заданной с приставкой
 * @param value
 * @param size
 * @return 
 */  
private double freq_Select(double value, String size){
    double result;
    switch (size){
          case ("Гц") -> result = value;
          case("кГц") -> result = value*1000;
          case("МГц") -> result = value*1000000;
          case("10E-6") -> {
             if (nominal!=0){
                 result = ((value)*nominal)/1000000;
             }
             else{
                 result= 0;
             }
            }
          default -> result = 0;
                
      }
    
    return result;
}
/**
 * Преобразование частоты в выходной формат
 * @param size
 * @return 
 */
private double get_freq_select(String size){
    double result;
    switch (size){
        case ("Гц") -> result =  freq;
        case("кГц") -> result = freq/1000;
        case("МГц") -> result = freq/1000000;
        case("10E-6") -> {
             if (nominal!=0){
                 result = ((freq)/nominal)*1000000;
             }
             else{
                 result= 0;
             }
            }
          default -> result = 0;
    }
    
    return result;   
} 
/**
 * ВОзвращает частоты в Гц
 * @return 
 */
public double getFreq(){
    return freq;
}
public String getFreq_Str(){
    BigDecimal decimalNumber = BigDecimal.valueOf(freq);
    String result = decimalNumber.stripTrailingZeros().toPlainString();
    return result;
}
/**
 * Возвращает частоту с заданной приставкой
 * @param size
 * @return 
 */
public double getFreq(String size){
    
    return get_freq_select(size);
    
}
public String getFreq_Str(String size){
    BigDecimal decimalNumber = BigDecimal.valueOf(get_freq_select(size));
    String result = decimalNumber.stripTrailingZeros().toPlainString();
    return result ;
}
/**
 * Устанавливает значение частоты
 * @param value 
 */
public void setFreq(double value){
    freq =  value;
    
}

public void setFreq(double value, String size){
     freq = freq_Select(value, size);
    
}
public void setFreq(String value, String size){
      freq = freq_Select(Utils.convertToDouble(value, 0), size);  
    
}

public void setFreq(String value, String size, String Nominal){
      setNominal(Nominal);
      freq = freq_Select(Utils.convertToDouble(value, 0), size);  
    
}
/**
 * Устанавливает значение номинальной частоты
 * @param value 
 */
public void setNominal(double value){
    nominal = value;
}
public void setNominal(String value){
    nominal = Utils.convertToDouble(value, 0);
}


  
}
