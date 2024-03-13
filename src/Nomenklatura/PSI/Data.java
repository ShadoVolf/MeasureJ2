/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Nomenklatura.PSI;

import Servers.MySql.GetData;
import java.util.HashMap;
import java.util.Vector;

/**
 *
 * @author dima
 */
public class Data extends measurej2.Utils.getData{
    private final Vector Fields;
    public Data(){
      Fields= new Vector();
      Fields.addElement("Name");
      Fields.addElement("ID");
      Fields.addElement("Text");
    }
  public String getSpcByID(String ID){
      String result;
      GetData t = new GetData("specification",MySqlHost);
      HashMap usl = new HashMap();
      usl.put("Sort", "0");
      usl.put("ID", ID);
      HashMap data=t.getRow(usl, Fields);
      result= data.get("Name").toString();
      
      return result;
  }  
    public String getIDBySpc(String Name){
      String result;
      GetData t = new GetData("specification",MySqlHost);
      HashMap usl = new HashMap();
      usl.put("Sort", "0");
      usl.put("Name", Name);
      HashMap data=t.getRow(usl, Fields);
      if (data.isEmpty()){
          measurej2.Utils.Message.ShowWarning("Отсутсвует специфиукация "+ Name);
      }
      result= data.get("ID").toString();
      return result;
  }
   public String getText(String ID){
      String result;
      GetData t = new GetData("specification",MySqlHost);
      HashMap usl = new HashMap();
      usl.put("Sort", "0");
      usl.put("ID", ID);
      HashMap data=t.getRow(usl, Fields);
      result= data.get("Text").toString();
      return result;
  }  
}
