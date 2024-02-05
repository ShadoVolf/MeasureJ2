/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Utils.DB;

import Servers.Apps.Send;
import java.util.HashMap;

/**
 *
 * @author dima
 */
public class Delete extends ConectionDB{
    
    public Delete(String Table) {
        super(Table);
    }
     public boolean Delete(HashMap usl){
        boolean result = false;
        if (ConnectionType.equals("HTTP")){
            HashMap data = new HashMap();
            data.put("DB", "mySql");
            data.put("Table", table);
            data.put("Usl", usl);
           result=(Boolean) Send.Data(data,"Delete", Host, port);
        }
        else if(ConnectionType.equals("mySql")){    
                Servers.MySql.GetData re = new Servers.MySql.GetData(table,MySQL_IP);  
                result=re.delete(usl);
                re.CloseDB();
      
            
        }
        
        return result;
   }
    
}
