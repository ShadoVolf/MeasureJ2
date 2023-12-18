/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MSK.RQ;

import Servers.Apps.Send;
import Servers.MSSql.GetData;
import java.util.HashMap;
import java.util.Vector;

/**
 *
 * @author dima
 */
public class Data extends measurej2.Utils.getData{
  public  String getMskCode(String Msk){
      String result;
      if (ConType.equals("HTTP")){
       result=(String) Send.Data(Msk,"GetMskKod", Host, Port);
      } 
      else {
      GetData t = new GetData("МСК",MSHost);
     result=t.getElement(Msk,"мскРеал", "мск"); 
      }
      return result;
  }   
   public String getMskReal(String MskCode){
      String result = "";
       if (ConType.equals("HTTP")){
         result=(String) Send.Data(MskCode,"GetMskReal", Host, Port);  
       }
    else {
      GetData t = new GetData("МСК",MSHost);
       result=t.getElement(MskCode,"мск", "мскРеал"); 
      }
      return result;
  }
     public  HashMap getMskOptions(String msk){
     HashMap data;
      if (ConType.equals("HTTP")){
         data=(HashMap) Send.Data(msk,"getMskRQ", Host, Port);  
       }
      else {
              GetData t = new GetData("МСК",MSHost);  
              Vector fields = new Vector();
              fields.addElement("НагрузочнаяЕмкость");
              fields.addElement("Участок");
              fields.addElement("Поларис");
              fields.addElement("КодНоменклатуры");
              fields.addElement("примечания");
              fields.addElement("ПМИ");
              fields.addElement("код Заказа");
              HashMap usl= new HashMap();
              usl.put("Sort", "0");
              usl.put("мскРеал", msk);
              data=t.getRow(usl, fields);
      }
     return data;
 }
}
