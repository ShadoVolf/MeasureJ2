/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Opr.Measure.Parameters;

import java.util.ArrayList;
import java.util.HashMap;
import measurej2.Utils.DB.Read;
import measurej2.Utils.Utility;

/**
 *
 * @author dima
 */
public class Spc_Data {
  
   /**
    * Возвращвет список спецификация для анализатора цепей если тип прибора не задан то все.
    * если задан то для конкретного прибора
    * @param Vna -  тип прибора
    * @return * - список спецификация ArrayList из HashMap таблица tr1300_spc
    */
  public ArrayList getList(String Vna){
      ArrayList result;
      Read re = new Read("vna_spc");
        HashMap usl=null;
         if (Vna!=null){
             usl = new HashMap();
             usl.put("VNA", Vna);
         }
       result =  re.ReadDistinct(usl, "Name");
      
      
      return result;
      
  } 
  /**
   * Возвращает список спецификаций с заданнным названием 
   * @param Name - название спецификации
   * @return 
   */
  public ArrayList getSpcListByName(String Name){
      ArrayList result;
      Read re = new Read("vna_spc");
      HashMap usl = new HashMap();
      usl.put("Name", Name);
      result = re.Read(usl, null, 0);
      
      
      return result;
  }
  /**
   * Возвращает спецификация для измерения
   * @param Name - название спецификации
   * @param VNA_Type - тип прибора (при типе "Все"
   * @return 
   */
  public HashMap getSpc(String Name, String VNA_Type){
      HashMap result =  new HashMap();
      Read re = new Read("vna_spc");
      HashMap usl = new HashMap();
      usl.put("Name", Name);
      usl.put("VNA", VNA_Type);
      ArrayList Fields = new ArrayList();
      Fields.add("ID");
      ArrayList temp  =re.Read(usl,Fields , 1); // Получаем номер спецификации а БД
      String SPC_ID;
      if (!temp.isEmpty()){ // Если спецификация найдена 
          SPC_ID = (String) ((HashMap)temp.get(0)).get("ID");
          HashMap usl1 = new HashMap();
          usl1.put("SPC_ID", SPC_ID);
          Read re_1 = new Read("vna_spc_data"); 
          ArrayList temp_result = re_1.Read(usl1, null, 0); //Получаем данные спецификации из БД
          result = Utility.Table_To_HashMap(temp_result, "Parametr", "Value"); //Преобразуем спецификацию в форму Map
          
      }
 
      return result;
  }
    
    
}
