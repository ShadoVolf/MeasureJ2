/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Utils;

import Servers.Apps.Send;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import static measurej2.Utils.SystemUtils.getIPLocal;


/**
 *
 * @author dima
 */
public class Utils {
    /**
     * Перобразование частоты из кГц в Мгц с удалением нулей припреобразовании
     * @param freq
     * @return 
     */
    public static String FreqToMhz(String freq){
        String result;
        BigDecimal f=BigDecimal.valueOf(Double.parseDouble(freq)).movePointLeft(3);
         result=f.toString();
         result=Utility.changetype(Double.valueOf(result));
        return result;
    } 
    /**
     * парсинг кода частоты для резонаторов типа спектр
     * @param freqkod
     * @return 
     */
    public static String FreqKodFormat(String freqkod){
        String fkf;
        String temp;
        if (freqkod.substring(0, 1).equals("(")){
            temp=freqkod.substring(1);
            if (temp.substring(temp.length()-1, temp.length()).equals(")")){
                temp=temp.substring(0,temp.length()-1);
  
                  }
            }
        else {
            temp=freqkod;
        }
        fkf=temp;
        for (int i=0; i<temp.length();i++){
                       if (temp.substring(i, i+1).equals(",")){
                           fkf=temp.substring(0, i)+"."+temp.substring(i+1);
                           break;
                       }
        }
        
        return fkf;
    }
    /**
     * Добавления лидирущих нулей в частоту при маркировке и печати
     * @param freq
     * @return 
     */
      public static String addNullsToFreq(String freq){
           String result=freq;
            if (freq.length()<7){
                               switch (freq.length()){
                                   case 6 -> result=freq+"0";
                                   case 5 -> result=freq+"00";
                                   case 3 -> result=freq+".000"; 
                               }
                              
                          }
           return result;
       } 
  /**
   * Преобразование строки в число с значением по умолчанию
   * @param strValue
   * @param defaultValue
   * @return 
   */    
   public static double convertToDouble(String strValue, double defaultValue) {
        try {
            return Double.parseDouble(strValue);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    } 
  
   /**
    * проверяет наличие регистрации программы в БД если ее нет регистрирует программу
    * @param ServerIP
    * @param ServerPort
    * @return 
    */
   public static String getID(String ServerIP, int ServerPort){
       String ID;
        HashMap temp = new HashMap();      
       temp.put("IP", getIPLocal());
       temp.put("Type", "MeasureJ2");
       temp.put("Serial", "User");
      Object te = Send.Data(temp,"getProgramID", ServerIP, ServerPort);
      if (te!=null)
        {
          ID=te.toString();
        }
      else 
      {
         Object tt=Send.Data(temp,"RegProgramID", ServerIP, ServerPort);
         ID=tt.toString();
      }
      if (ID==null){
          ID="";
      }
      measurej2.Options.Options.setID(ID);
      return ID;
  }
  /**
   * Записывает статус программы в БД
   * @param ID
   * @param ServerIP
   * @param ServerPort
   * @return 
   */ 
     public static boolean setStatus(String ID,String ServerIP, int ServerPort){
      boolean f;
     Object tt = Send.Data(ID, "setStatus", ServerIP, ServerPort);
     String res="";
     if (tt!=null){
       res=tt.toString();  
     }
     f = res.equals("True");
      return f;
  }
}
