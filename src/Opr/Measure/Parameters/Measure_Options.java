/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Opr.Measure.Parameters;


import java.util.ArrayList;
import java.util.List;
import measurej2.Utils.DB.Read;
import measurej2.Utils.Utility;

/**
 *
 * @author dima
 */
public class Measure_Options {
    
  /**
   * Возвращает список типов измерений
   * @return 
   */  
   public static List getMeasureTypeList(){
       List result;
       
       Read re = new Read("vna_measure_type");
       ArrayList temp = re.Read(null, null, 0);
       result = Utility.Table_To_ArrayList(temp, "Name");
       return result;
   } 
    
}
