
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Conection;

import java.awt.Image;
import java.io.IOException;
import java.util.HashMap;

import java.util.ArrayList;
import javax.imageio.ImageIO;
import measurej2.MeasureJ2;
import measurej2.Utils.Forms.warningMesFrame;

/**
 *
 * @author dima
 */
public class ConnectToServers {
    private static boolean change=false;

    public static boolean TestServers(HashMap config){
        boolean Error=false;
        String AppServerIP=config.get("Application_Server_Main").toString();
        Integer AppServerPort=Integer.valueOf(config.get("Application_Server_Main_Port").toString());
        Error =ConnectToApps(AppServerIP,AppServerPort);
        if (Error){
            AppServerIP=config.get("Application_Server_Reserv").toString();
            AppServerPort=Integer.valueOf(config.get("Application_Server_Reserv_Port").toString());
            Error=ConnectToApps(AppServerIP,AppServerPort);   
            if (Error){
                String MySqlServerIP=config.get("MySql_Server_Main").toString();
                Integer MySqlServerPort=Integer.valueOf(config.get("MySql_Server_Main_Port").toString()); 
                Error=ConnectToMySql(MySqlServerIP,MySqlServerPort);
                if (Error){
                     MySqlServerIP=config.get("MySql_Server_Reserv").toString();
                     MySqlServerPort=Integer.valueOf(config.get("MySql_Server_Reserv_Port").toString()); 
                     Error=ConnectToMySql(MySqlServerIP,MySqlServerPort);
                     if (Error){
                        MySqlServerIP=config.get("MySql_Server_Control").toString();
                     MySqlServerPort=Integer.valueOf(config.get("MySql_Server_Control_Port").toString()); 
                     Error=ConnectToMySql(MySqlServerIP,MySqlServerPort); 
                     if (Error){
                         if (!change){
                         ChangeServers ch = new ChangeServers(config);
                         
                         ch.setTitle("Смена данных серверов");
                          Image image = null;
                                     try {
                                          image = ImageIO.read(MeasureJ2.class.getResourceAsStream("Images/servers32.png"));
                                          ch.setIconImage(image);
                                         } catch (IOException ex) {
                                            
                                            }
                                             ch.setLocationRelativeTo(null);
                                             ch.setVisible(true);
                                             change=true;
                                             
                         }
                         else {             
                              Image image = null;
                                     try {
                                          image = ImageIO.read(MeasureJ2.class.getResourceAsStream("Images/servers32.png"));
                                         } catch (IOException ex) {
                                            
                                            }
                                              RepeatConnect rt = new RepeatConnect();
                                                 rt.setTitle("Смена данных серверов");
                                                 rt.setIconImage(image);
                                                 rt.setLocationRelativeTo(null);
                                                 rt.setVisible(true);
                         }
                                             
                     }
                     }
                }
                
            }
        }
        ArrayList s=Options.ServerList.getServerList("Application");
      for (int i=0; i<s.size();i++){
          
          HashMap tempserver=(HashMap)s.get(i);
          
          
          
          if ((Boolean)tempserver.get("Online")){
              measurej2.Options.Options.setAppsStatus(true);
              measurej2.Options.Options.setConnectionType("HTTP");
         //***************************************************   
       
       if (tempserver.get("ID").toString().equals("1")){
                 measurej2.Options.Options.setApplication(tempserver);  
              }
    
         //***************************************************************  
          //*******************************************************************
     /*
          if (measurej2.Options.Options.getApplication()!=null){
                   if (Long.valueOf(measurej2.Options.Options.getApplication().get("AccessTime").toString())>Long.valueOf(tempserver.get("AccessTime").toString())){
                  // if(measurej2.Options.Options.getApplication().get("IP").toString().equals("127.0.0.1")){
                    measurej2.Options.Options.setApplication(tempserver);   
                   }
              }
              else {
              measurej2.Options.Options.setApplication(tempserver);
              }
     */
       //***************************************************************************************
          
          }
      }
          s=Options.ServerList.getServerList("MySQL");
      for (int i=0; i<s.size();i++){
          
          HashMap tempserver=(HashMap)s.get(i);
          if ((Boolean)tempserver.get("Online")){
              measurej2.Options.Options.setMySQLStatus(true);
              if (!measurej2.Options.Options.getAppsStatus()){
                measurej2.Options.Options.setConnectionType("MySQL"); 
              }
              if (measurej2.Options.Options.getMySQLRead()!=null){
                   if (tempserver.get("Role").toString().equals("Slave")){
                    measurej2.Options.Options.setMYSQLRead(tempserver);   
                   }
              }
              else {
              measurej2.Options.Options.setMYSQLRead(tempserver);
              }
              if (measurej2.Options.Options.getMySQLWrite()!=null){
                   if (tempserver.get("Role").toString().equals("Master")){
                    measurej2.Options.Options.setMYSQLWrite(tempserver);   
                   }
              }
              else {
              measurej2.Options.Options.setMYSQLWrite(tempserver);
              }
          }
      }
        s=Options.ServerList.getServerList("MSSQL");
      for (int i=0; i<s.size();i++){
          
          HashMap tempserver=(HashMap)s.get(i);
          if ((Boolean)tempserver.get("Online")){
              measurej2.Options.Options.setMSSQLStatus(true);

              if (measurej2.Options.Options.getMSSQL()!=null){
                   if (tempserver.get("Role").toString().equals("Master")){
                    measurej2.Options.Options.setMSSQL(tempserver);   
                   }
              }
              else {
              measurej2.Options.Options.setMSSQL(tempserver);
              }
              
          }
      }
      measurej2.Options.Options.setFTPStatus(true);
    //   s=Options.ServerList.getServerList("FTP");
   /*    
      for (int i=0; i<s.size();i++){
          
          HashMap tempserver=(HashMap)s.get(i);
          if ((Boolean)tempserver.get("Online")){
              measurej2.Options.Options.setFTPStatus(true);

              if (measurej2.Options.Options.getFTP()!=null){
                   if (tempserver.get("Role").toString().equals("Master")){
                    measurej2.Options.Options.setFTP(tempserver);   
                   }
              }
              else {
              measurej2.Options.Options.setFTP(tempserver);
              }
              
          }
      }
*/
      if (measurej2.Options.Options.getAppsStatus()&measurej2.Options.Options.getFTPStatus()&measurej2.Options.Options.getMsSQLStatus()&measurej2.Options.Options.getMySQLStatus()){
          
      }
      else{
      warningMesFrame fr= new warningMesFrame();
      fr.setVisible(true);
      String [] snt= new String[5];
      snt[0]="Внимание! \n";
      snt[1]="Сервера:  ";
      if (!measurej2.Options.Options.getAppsStatus()){
         snt[1]=snt[1]+"HTTP ";
      }
       if (!measurej2.Options.Options.getFTPStatus()){
          snt[1]=snt[1]+"FTP ";
      }
       if (!measurej2.Options.Options.getMsSQLStatus()){
          snt[1]=snt[1]+"MSSQL ";
      } 
       if (!measurej2.Options.Options.getMySQLStatus()){
          snt[1]=snt[1]+"MySQL ";
      } 
      snt[2]="недоступны. \n";
      snt[3]="Часть возможностей программы может быть заблокированнно.\n";
      snt[4]="Обратитесь к Администратору"; 
      fr.setText(snt);
      }
          
       return Error; 
    }
    private static boolean ConnectToMySql(String IP,Integer Port){
          boolean Error=false;
          Servers.MySql.Operations t = new Servers.MySql.Operations(IP,Port);
          ArrayList servers=t.getServerList("MySql");
         if (servers!=null){
            if (!servers.isEmpty()){
              Options.ServerList.setServerList("MySQL", servers);
              Servers.MySql.Operations.testServerList();
              ArrayList apps = t.getServerList("Aplication");
              Options.ServerList.setServerList("Application", apps);
              Servers.Apps.Operations.testServerList();
              ArrayList ftp = t.getServerList("FTP");
              Options.ServerList.setServerList("FTP", ftp);
             // Servers.FTP.Operations.testServerList();
              ArrayList ms = t.getServerList("MSSQL");
              Options.ServerList.setServerList("MSSQL", ms);
              Servers.MSSql.Operations.testServerList();
            }
            else {
                Error=true;
            }
        }
        else {
            Error=true;
        }
        return Error;
    }
    private static boolean ConnectToApps(String IP, Integer Port){
        boolean er=false;
        Servers.Apps.Operations  t= new Servers.Apps.Operations(IP,Port);
        ArrayList servers=t.getServerList("Aplication");
        if (servers!=null){
            if (!servers.isEmpty()){
              Options.ServerList.setServerList("Application", servers);
              Servers.Apps.Operations.testServerList();  
              ArrayList my=t.getServerList("MySql");
              Options.ServerList.setServerList("MySQL", my);
              Servers.MySql.Operations.testServerList();
              ArrayList ftp = t.getServerList("FTP");
              Options.ServerList.setServerList("FTP", ftp);
              //Servers.FTP.Operations.testServerList();
              ArrayList ms = t.getServerList("MSSQL");
              Options.ServerList.setServerList("MSSQL", ms);
              Servers.MSSql.Operations.testServerList();
            }
            else {
                er=true;
            }
        }
        else {
            er=true;
        }
        
        return er;
    }
}
