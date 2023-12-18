/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Login;

import DiskUtils.DiskUtils;
import Servers.Apps.Send;
import Servers.MySql.Connect;
import Utils.GetElementsArray;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;



/**
 *
 * @author dima
 */
public class KeySearch {
    
    public static ArrayList KeySearch(){
   ArrayList DiskSerials= new ArrayList();
   HashMap temp=DiskUtils.getDisksSerials();
        for (Iterator it = temp.keySet().iterator(); it.hasNext();) {
            Object key = it.next();
            DiskSerials.add(temp.get(key).toString());
        }
   return DiskSerials;
    }
    
    public static HashMap getUserEkey(){
        HashMap user= new HashMap();
        HashMap data = new HashMap();
        String Host;
        int port;
        if (measurej2.Options.Options.getConnectionType().equals("HTTP")){
            Host=measurej2.Options.Options.getApplication().get("IP").toString();
            port=Integer.valueOf(measurej2.Options.Options.getApplication().get("Port").toString());
            data.put("EKey", KeySearch());
           user=(HashMap) Send.Data(data,"GetUserLogin", Host, port);
          
        }
        else if(measurej2.Options.Options.getConnectionType().equals("MySQL")) {
          GetElementsArray t = new GetElementsArray("mySql","пользователи");
          ArrayList eKeys=KeySearch();
            for (Object eKey : eKeys) {
                HashMap temp=new HashMap();
                temp.put("EKey", eKey);
                HashMap usertemp=getUser(temp);
                if (usertemp.size()>0){
                    user=usertemp;
                    user.put("authorization", true);
                    break;
                }
                else {
                   user.put("authorization", false); 
                }
            }
          
          
      }
        return user;
    }
      public static HashMap getUser(HashMap data){
       HashMap user = new HashMap();
       GetElementsArray tt = new GetElementsArray("mySql","пользователи");
       try {
           HashMap usl = new HashMap();
           for (Iterator it = data.keySet().iterator(); it.hasNext();) {
               Object key = it.next();
               usl.put(key.toString(), data.get(key).toString());
           }
           usl.put("Sort", "0");
           Vector tem=tt.GetElementsHashMap(usl, null, 0, 0, Connect.Connect(measurej2.Options.Options.getMySQLRead().get("IP").toString()));
           if (tem!=null){
               if (tem.size()==1){
              user=(HashMap) tem.get(0);
               }
           }
           
       } catch (SQLException ex) {
           
       }
       
   return user;    
  } 
}
