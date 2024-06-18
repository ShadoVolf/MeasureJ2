/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Equipment.NetworkAnalyzer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import measurej2.Utils.DB.Read;
import measurej2.Utils.XML_DATA;

/**
 *
 * @author dima
 */
public class VNA_Options {
    
    private ArrayList vnatypes;
    
    public ArrayList getVNATypes(){
        return vnatypes;
    }
    /**
     * 
     * @return  Возвращает список типов векторных анализаторов цепей
     */
    public ArrayList Get_VNA_Types(){
        var result= new ArrayList();
         Read re = new Read("Machine_type");
         HashMap usl = new HashMap();
       usl.put("Type", "VNA");
       List Fields= new ArrayList();
       Fields.add("Name");
       Fields.add("Path");
     vnatypes=re.Read(usl, Fields,0);
      for (Object t:vnatypes){
             HashMap temph=(HashMap)t;
             result.add(temph.get("Name").toString());
         }
     return result;
    }
    /**
     * 
     * @return Возвращает список типов четырехполюсников
     */
     public ArrayList Get_VNA_PRC_Types(){
        var result= new ArrayList();
         Read re = new Read("VNA_PRS_Type");
         ArrayList temp=re.Read(null, null,0);
         for (Object t:temp){
             HashMap temph=(HashMap)t;
             result.add(temph.get("SNl").toString()+"("+temph.get("R").toString()+") IN "+temph.get("In").toString()+" OUT "+temph.get("Out").toString());
         }
     return result;
    }
     /**
      * 
      * @return Возвращает список каллибровочных наборов
      */
 public ArrayList Get_VNA_Call_Types(){
        var result= new ArrayList();
         Read re = new Read("VNA_CALL_Type");
         ArrayList temp=re.Read(null, null,0);
         for (Object t:temp){
             HashMap temph=(HashMap)t;
             result.add(temph.get("Name").toString()+"("+temph.get("Sostav").toString()+")");
         }
     return result;
    }
 /**
  * Возвращает параметры калибрововчного набора по его серийному номеру.
  * @param Serial
  * @return 
  */
 public HashMap Get_Cal_PRC_Parameters(String Serial){
     HashMap result =  new HashMap();
     Read re = new Read("vna_call");
     HashMap usl = new HashMap();
     usl.put("SN", Serial);
     ArrayList temp =  re.Read(usl, null, 0);
     if (!temp.isEmpty()){
         result = (HashMap)temp.get(0);
     }
     return result;
 }
 /**
  * Читает с диска файл с опициями VNA
  * @return 
  */
 public HashMap ReadOptions(){
     HashMap result;
     XML_DATA xml= new XML_DATA("VNAOptions");
      result=xml.read_HashMap();
     return result;
             
 }
 /**
  * Возвращает цстройство по бар коду.
  * @param Table - Таблица устройтсв
  * @param barcode - бар код
  * @return 
  */
 public HashMap  getByCode(String Table, String barcode){
    HashMap result= new HashMap();
    Read re = new Read(Table);
    HashMap usl = new HashMap();
    usl.put("Bar_Code", barcode);
    String[] tempstr=(String[])Constants.getOptionsFilelds().get(Table);
    ArrayList Fields = new ArrayList(Arrays.asList(tempstr));
     ArrayList temp=re.Read(usl, Fields, 0);
     if (temp!=null){
         if (!temp.isEmpty()){
             result=(HashMap)temp.get(0);
         }
     }
    return result;
 }

}
