/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Utils.DB;

import Servers.Apps.Send;
import Servers.MySql.Connect;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author dima
 */
public class Append extends ConectionDB{
  
    public Append(String Table) {
        super(Table);
    }
  
    public void SaveTODB(Vector Data){
        if (ConnectionType.equals("HTTP")){
            HashMap data = new HashMap();
            data.put("DB", "mySql");
            data.put("Table", table);
            data.put("Data", Data);
          Send.Data(data,"SaveTable", Host, port);
          HashMap data_ = (HashMap)Data.get(0); // Получаем данные в формате таблицы
          data_.put("Command", "add_Psi_operation");
          Send.Data(data_,"Spektr", Host, port); // ВЫполняем запись в таблицу операции
        }
        else if(ConnectionType.equals("mySql")){
            Utils.SaveIntoBase s = new Utils.SaveIntoBase("mySql",table);
            java.sql.Connection base;
            try {
                base = Connect.Connect(MySQL_IP);
                s.insert(Data, base);
                
            } catch (SQLException ex) {
                Logger.getLogger(Append.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            
        }   
    }
    
       
}
