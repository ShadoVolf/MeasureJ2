/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Nomenklatura.RQ;

import Servers.Apps.Send;
import Servers.MSSql.GetData;
import java.util.HashMap;
import java.util.Vector;
import measurej2.Utils.Utility;

/**
 *
 * @author dima
 */
public class Data extends measurej2.Utils.getData{
    public String getNomeenklaturaName(String spcCode){
          String result;
           if (ConType.equals("HTTP")){
               result=(String) Send.Data(spcCode,"GetNomenklaturaNameByID", Host, Port);
           } 
           else {
                GetData t1 = new GetData("Номенклатура",MSHost); 
                result=t1.getElement(spcCode,"номенклатура" , "наименование");
           }
          return result;
          
      }
       public String getNomeenklaturaCode(String spcName){
          String result;
        if (ConType.equals("HTTP")){
               result=(String) Send.Data(spcName,"getNomenklaturaIDByName", Host, Port);
           }
        else {
          GetData t1 = new GetData("Номенклатура",MSHost); 
          result=t1.getElement(spcName,"наименование", "номенклатура");
        }
          return result;
          
      }
       public String getNomeenklaturaCodeByID(String Msk){
          String result = "";
          if (ConType.equals("HTTP")){
              result=(String) Send.Data(Msk,"GetNomKod", Host, Port);
          }

          return result;
          
      }
       public String getNominalByID(String ID){
           String result;
           GetData t1 = new GetData("Номенклатура",MSHost); 
          result=t1.getElement(ID,"номенклатура", "частота");
           
           return result;
       }
        public Vector getSpc(String Type){
        Vector result = new Vector();
        if (ConType.equals("HTTP")){
            result=(Vector) Send.Data(Type,"GetSpcRQ", Host, Port);
        }
        else if(ConType.equals("MySQL")){
        
          GetData t1 = new GetData("НомРКНомера",MSHost);
            String type=t1.getElement(Type,"НомерРК" , "Код");
            GetData t = new GetData("Номенклатура",MSHost);
            Vector Fields = new Vector();
            Fields.addElement("номенклатура");
            Fields.addElement("наименование");
            HashMap usl = new HashMap();
            usl.put("Sort", "наименование");
            usl.put("РКНомер", type);
            result=Utility.getSingleVector(t.getArray(usl, Fields),"наименование");
        }
        
        return result;
    }
}
