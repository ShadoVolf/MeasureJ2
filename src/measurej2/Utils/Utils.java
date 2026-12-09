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
     * Нормализация кодового обозначения для изделий типа «спектр» (РК731 / ФП2Р1-731).
     * Обозначение может быть записано в БД в произвольной форме: со скобками и без,
     * с любым разделителем кодов (запятая, точка с запятой, точка, пробел):
     * (7, 13), 7, 13, 7;13, 7.13, 7. 13, [7 13].
     * В скрипт маркировки обозначение всегда выводится в едином виде: 7, 13 —
     * коды через запятую с пробелом, без скобок.
     * @param freqkod кодовое обозначение из БД (поле «текстМаркировки» либо «примечания»)
     * @return нормализованное обозначение для скрипта маркировки
     */
    public static String FreqKodFormat(String freqkod){
        if (freqkod==null){
            return "";
        }
        String temp=freqkod.trim();
        // Снимаем круглые и квадратные скобки по краям записи
        if (temp.startsWith("(")||temp.startsWith("[")){
            temp=temp.substring(1);
        }
        if (temp.endsWith(")")||temp.endsWith("]")){
            temp=temp.substring(0, temp.length()-1);
        }
        temp=temp.trim();
        // Разбиваем запись на коды по любому разделителю: , ; . и пробельные символы
        String[] parts=temp.split("[,;.\\s]+");
        ArrayList<String> codes=new ArrayList<>();
        for (String part:parts){
            String code=part.trim();
            if (!code.isEmpty()){
                codes.add(code);
            }
        }
        if (codes.isEmpty()){
            return temp;
        }
        // Коды объединяются через запятую с пробелом в едином формате
        return String.join(", ", codes);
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
