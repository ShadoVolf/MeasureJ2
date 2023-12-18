/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Delivery.VP;

import Servers.Apps.Send;
import Servers.MySql.GetData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;
import measurej2.Utils.Utility;


/**
 *
 * @author dima
 */
public class getData extends measurej2.Utils.getData {
    
    
    
   public ArrayList getLotCodes(){
       ArrayList result= new ArrayList();
       if (ConType.equals("HTTP")){
        result=(ArrayList) Send.Data("LotCodes","GetLotCodes", Host, Port);
        }
       return result;
   }
   public ArrayList getLots(){
      ArrayList result= new ArrayList();
       if (ConType.equals("HTTP")){
        result=(ArrayList) Send.Data("Lots","GetLotCodes", Host, Port);
        }
       return result; 
   }
   public ArrayList getNomForLot(String Lot){
       ArrayList result= new ArrayList();
       if (ConType.equals("HTTP")){
        result=new ArrayList((Vector) Send.Data(Lot,"GetLotCodes", Host, Port));
        }
       return result;  
   }
   public HashMap getFullLot(String ID){
       HashMap result= new HashMap();
       if (ConType.equals("HTTP")){
        result= (HashMap)Send.Data(ID,"GetNomForLot", Host, Port);
       }
       return result;
    }
   public Vector getLotRk(String Code){
       GetData t1= new GetData("LotRK",MySqlHost);
        HashMap usl= new HashMap();
        usl.put("Lot", Code);
        usl.put("Sort", "0");
        Vector Fields = new Vector();
        Fields.addElement("ID");
        Fields.addElement("Count");
        Fields.addElement("_Date");
        Vector temp=t1.getArray(usl, Fields);
        return temp;
   }
    public HashMap getLotRkByID(String ID){
       GetData t1= new GetData("LotRK",MySqlHost);
        HashMap usl= new HashMap();
        usl.put("ID", ID);
        usl.put("Sort", "0");
        Vector Fields = new Vector();
        Fields.addElement("ID");
        Fields.addElement("Count");
        Fields.addElement("Lot");
        Fields.addElement("Numbers");
        Vector temp=t1.getArray(usl, Fields);
        HashMap result= (HashMap)temp.get(0);
        return result;
   }    
    public boolean DeleteLot(String ID){
       boolean result = false; 
     if (ConType.equals("HTTP")){
        Send.Data(ID,"DeleteLot", Host, Port);
       }   
        return result;
    }
}
