/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Utils.DB;

/**
 *
 * @author dima
 */
public class ConectionDB {
      public final String Host;
       public final int port;
       public final String table;
       public final String ConnectionType;
       public final String MySQL_IP;
   public ConectionDB(String Table){
       table=Table;
       Host=measurej2.Options.Options.getApplication().get("IP").toString();
       port=Integer.valueOf(measurej2.Options.Options.getApplication().get("Port").toString());
       ConnectionType=measurej2.Options.Options.getConnectionType();
       MySQL_IP=measurej2.Options.Options.getMySQLRead().get("IP").toString();
   }
}
