/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Opr.Measure.Parameters;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 *
 * @author dima
 */
public class FiltrPH {
    private static final LinkedHashMap<String,Integer> filtr =  new LinkedHashMap<>();
    static {
       filtr.put("1Гц", 1);
       filtr.put("2Гц", 2);
       filtr.put("3Гц", 3);
       filtr.put("5Гц", 5);
       filtr.put("7Гц", 7);
       filtr.put("10Гц", 10);
       filtr.put("15Гц", 15);
       filtr.put("20Гц", 20);
       filtr.put("30Гц", 30);
       filtr.put("50Гц", 50);
       filtr.put("70Гц", 70);
       filtr.put("100Гц", 100);
       filtr.put("150Гц", 150);
       filtr.put("300Гц", 300);
       filtr.put("1кГц", 1000);
       filtr.put("3кГц", 3000);
       
       
    }
    private int data;
 //Кноструктор для входного типа String   
    public FiltrPH(String temp){
        if (filtr.containsKey(temp)){
            data = filtr.get(temp);
        }
        else {
            data = 100;
        }
    }
 //Конструктор для входного типа int   
    public FiltrPH(int temp){
        if (filtr.containsValue(temp)){
            data =temp;
            
        }
        else {
            
            data = 100;
        }
    }
    /**
     * Возвращает значение фильтра в виде целового значения
     * @return 
     */
    public int getValue(){
        return data;       
    }
    /**
     * Возвращает список возможных значение фильтра ПЧ в виде строк
     * @return 
     */
    public static ArrayList<String> GetFiltrStrList(){
        ArrayList result = new <String>ArrayList();
        for (String key: filtr.keySet()){
            result.add(key);
        }
        
        
        return result;
    }
    /**
     * Возвращает значение фильтра в ивде строки
     * @return 
     */
    public  String getString(){
        String result=null;
        for (Map.Entry<String, Integer> entry : filtr.entrySet()) {
            if (entry.getValue() == data) {
                result = entry.getKey();
            }
        }
        
        return result; 
    }
    /**
     * Устанавливает значение фильтра в  в виде целого числа
     * @param temp 
     */
    public void setValue(int temp){
       if (filtr.containsValue(temp)){
            data =temp;
            
        }
        else {
            
            data = 100;
        } 
    }
   /**
    * Устанавливает значение фильтра в виде строки
    * @param temp 
    */ 
   public void setString(String temp) {
         if (filtr.containsKey(temp)){
            data = filtr.get(temp);
        }
        else {
            data = 100;
        }
       
   }
}
