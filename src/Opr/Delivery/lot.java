/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Delivery;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;
import measurej2.Utils.DB.Append;
import measurej2.Utils.DB.Delete;
import measurej2.Utils.DB.Read;
import measurej2.Utils.Utility;

/**
 *
 * @author dima
 */
public class lot {
  private HashMap Protokol;
  private String ID;
  private HashMap ProtokolPrefix;
  
  
  
  public lot(String id, boolean load){
      Protokol= new HashMap();
      ProtokolPrefix= new HashMap();
      ID=id;
      if (load){
          Read re=new Read("delivery");
          HashMap usl= new HashMap();
          usl.put("Sort", "Protokol_Code");
          usl.put("Transaction_Code", id);
         // Vector pr_list=re.Read(usl, null);
         // ArrayList list= Utility.Vector_To_ArrayList(pr_list, "Protokol_Code");
         ArrayList list=Utility.Table_To_ArrayList(re.Read(usl, null,0), "Protokol_Code");
          list.forEach((key) -> {
              addProtokol(key.toString(),load);
          });
          
      }

     
}
public HashMap getProtokolData(String code,String pref,boolean load){
       HashMap result;
       if (load){
           Read re= new Read("delivery_data");
           HashMap usl= new HashMap();
           usl.put("Sort", "N");
           usl.put("Protokol_Code", code);
           usl.put("Transaction_Code", getID());
           result=re.Read(usl, null, "N");
       }
       else{
        measurej2.Utils.DB.Read re = new measurej2.Utils.DB.Read("BarCode_Prefix");   
        String data_table=re.Read(pref, "prefix", "table");
       String Field=re.Read(pref, "prefix", "index_Field");
       measurej2.Utils.DB.Read re1 = new measurej2.Utils.DB.Read(data_table);
       HashMap usl= new HashMap();
       usl.put("Sort", "N");
       usl.put(Field, code);
       result= re1.Read(usl, null,"N");
       }
       return result;
       
   }  
  
 public void addProtokol(String P_ID,boolean load){
     String barcode_Data=P_ID.substring(3);
     String prefix=P_ID.substring(0,3);
     HashMap Data=getProtokolData(barcode_Data,prefix,load);
     Protokol.put(barcode_Data, Data);
     ProtokolPrefix.put(barcode_Data, prefix);
 } 
 public String getProtokolPrefix(String P_ID){
     return ProtokolPrefix.get(P_ID).toString();
 }
 public void delProtokol (String P_ID){
     Protokol.remove(P_ID);
 }
 public HashMap getProtokol(String P_ID){
     return (HashMap)Protokol.get(P_ID);
 }
 public ArrayList getProtokolList(){
     ArrayList result= new ArrayList();
      for (Iterator it = Protokol.keySet().iterator(); it.hasNext();) {
          Object key = it.next();
          result.add(key.toString());
      }
    return result; 
 }
 public ArrayList getProtokolListDB(){
     ArrayList result= new ArrayList();
      
    return result; 
 }
 public void setID(String id){
     ID=id;
 }
 public String getID(){
     return ID;
 }
 public void Clear(){
     Protokol= new HashMap();
     ProtokolPrefix= new HashMap();
     ID="00000";
 }
 public ArrayList getResonatorNumbers(String P_ID){
     ArrayList result= new ArrayList();
     HashMap temp_p= getProtokol(P_ID);
      for (Iterator it = temp_p.keySet().iterator(); it.hasNext();) {
          Object key = it.next();
          result.add(key.toString());
      }
    return result; 
 }   
 
public void deleteResonatorsNumbers(String P_ID, String Resonator_Serial){
    HashMap result=(HashMap)Protokol.get(P_ID);
    result.remove(Resonator_Serial);
}
public void addResonatorNumber(String P_ID, String Resonator_Serial,HashMap R_data){
    HashMap result=(HashMap)Protokol.get(P_ID);
    result.put(Resonator_Serial, R_data);
}
private ArrayList getParametersList(){
      ArrayList Par_List= new ArrayList();
            measurej2.Utils.DB.Read re = new measurej2.Utils.DB.Read("spc_auto_norm_parameters"); 
            HashMap USL= new HashMap();
            USL.put("Sort", "ID");
            //Vector Fields= new Vector();
            //Fields.addElement("ID");
            //Fields.addElement("Parametr_PSI_Field");
            //Vector Parameters=re.Read(USL, Fields);
            ArrayList Parameters=re.Read(USL, null, 0);
            if (Parameters!=null){
                if (!Parameters.isEmpty()){
                    Par_List=Utility.Table_To_ArrayList(Parameters, "Parametr_PSI_Field");
                }
            }
          return Par_List;  
}

private void Compress(){
    ArrayList Par_List=getParametersList();
      for (Iterator it = Protokol.keySet().iterator(); it.hasNext();) {
          Object key = it.next();
          HashMap Current_Protokol=(HashMap)Protokol.get(key);
            for (Iterator it1 = Current_Protokol.keySet().iterator(); it1.hasNext();) {
                    Object Resonator_N = it1.next();
                    HashMap Resonator_Data=(HashMap)Current_Protokol.get(Resonator_N);
                    ArrayList temp = new ArrayList();
                        for (Iterator it2 = Resonator_Data.keySet().iterator(); it2.hasNext();){
                              Object data_key = it2.next();
                              if (!Par_List.contains(data_key)){
                                  if (!data_key.equals("Date")&!data_key.equals("Spc")&!data_key.equals("Nominal")&!data_key.equals("Status")&!data_key.equals("Measure_ID")&!data_key.equals("MSK")&!data_key.equals("N")&
                                          !data_key.equals("Msk")&!data_key.equals("PH_OCS")&!data_key.equals("PH_Analyser")){
                                        
                                        temp.add(data_key);
                                  }
                              }
                              
                        }
              for (Iterator it3 = temp.iterator(); it3.hasNext();) {
                  Object key1 = it3.next();
                  Resonator_Data.remove(key1.toString());
              }
                      Resonator_Data.put("Transaction_Code", getID());
                      Resonator_Data.put("prefix", getProtokolPrefix(key.toString()));
                }
          
          }
          
}
public void SaveToDelivery(){
    Compress();
    measurej2.Utils.DB.Read re = new measurej2.Utils.DB.Read("delivery");
    Integer count=re.Count("Transaction_Code", getID());
    if (count!=0){
      deleteAll();  
    }
    
        Vector data= new Vector();
        for (Iterator it = Protokol.keySet().iterator(); it.hasNext();){
            Object key = it.next();
            HashMap dt =new HashMap();
            dt.put("Transaction_Code", getID());
            dt.put("Date_stamp", Utility.getDateStamp());
            dt.put("Protokol_Code", getProtokolPrefix(key.toString())+key.toString());
            HashMap Current_Protokol = new HashMap();
            Current_Protokol=(HashMap)Protokol.get(key);
            String spc = "";
             for (Iterator it2 = Current_Protokol.keySet().iterator(); it2.hasNext();){
                              Object data_key = it2.next();
                             HashMap data_temp = (HashMap)Current_Protokol.get(data_key);
                             spc=data_temp.get("Spc").toString();
                             data_temp.put("Protokol_Code", key.toString());
                            // break;
                              
             }
            dt.put("Spc", spc); 
            data.addElement(dt);
            
            Vector data_pr=Utility.Hashmap_To_Vector(Current_Protokol);
            Append ap1=new Append("delivery_data");
            ap1.SaveTODB(data_pr);
            
            
        }
        measurej2.Utils.DB.Append ap = new measurej2.Utils.DB.Append("delivery");
        ap.SaveTODB(data);
        
    
}

private void deleteAll(){
      Read t1= new Read("delivery");
          Integer TrCount=t1.Count("Transaction_Code",getID());
          if (TrCount>0){
              DeleteDelivery(getID());
             }
}
public static void DeleteDelivery(String Tran_Code){
              Delete d1= new Delete("delivery");
              HashMap usl = new HashMap();
              usl.put("ID", "Transaction_Code");
              usl.put("Value",Tran_Code);
              d1.Delete(usl);
              Delete d2= new Delete("delivery_data");
              d2.Delete(usl);
    
}

}
