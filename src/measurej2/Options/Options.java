/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Options;

import java.util.HashMap;

/**
 *
 * @author dima
 */
public class Options {
  private static  String ConnectionType;
  private static boolean AppsStatus;
  private static boolean MySQLStatus;
  private static boolean MSSQLStatus;
  private static boolean FTPStatus;
  private static HashMap MySqlRead;
  private static HashMap MySqlWrite;
  private static HashMap MSSQL;
  private static HashMap FTP;
  private static HashMap Application;
  private static HashMap User;
  private static String eKey;
  private static final String ProgramName="MeasureJ2";
  private static final String Version="1.0.9";
  private static String MarkerType;
  private static String ID;
  
  
 public static void setID(String id){
      ID=id;
  } 
 public static String getID(){
      return ID;
  }
  public static void setMarkerType(String Marker){
      MarkerType=Marker;
  }
  public static String getMarkerType(){
      return MarkerType;
  }
  public static String getProgramName(){
      return ProgramName;
  }
   public static String getVersion(){
      return Version;
  }
  public static  HashMap getActiveServer(){
      HashMap result= new HashMap();
      if (ConnectionType.equals("HTTP")){
          result=Application;
      }
      else if (ConnectionType.equals("MySQL")){
        result=MySqlWrite;  
      }
      return result;
  }
  
  public static String getEkey(){
      return eKey;
  }
  public static void seteKey(String temp){
      eKey=temp;
  }
  public static HashMap getUser(){
      return User;
  }
  public static void setUser(HashMap temp){
      User=temp;
  }
  public static HashMap getApplication(){
      return Application;
  }
  public static void setApplication(HashMap temp){
      Application=temp;
  }
   public static HashMap getMySQLRead(){
      return MySqlRead;
  }
  public static void setMYSQLRead(HashMap temp){
      MySqlRead=temp;
  }
    public static HashMap getMySQLWrite(){
      return MySqlWrite;
  }
  public static void setMYSQLWrite(HashMap temp){
      MySqlWrite=temp;
  }
    public static HashMap getMSSQL(){
      return MSSQL;
  }
  public static void setMSSQL(HashMap temp){
      MSSQL=temp;
  }
    public static HashMap getFTP(){
      return FTP;
  }
  public static void setFTP(HashMap temp){
      FTP=temp;
  }
  public static String getConnectionType(){
      if (ConnectionType==null){
         ConnectionType="HTTP"; 
      }
      return ConnectionType;
  }
  public static void setConnectionType(String temp){
      ConnectionType=temp;
  }
  public static boolean getAppsStatus(){
      return AppsStatus;
  }
  public static void setAppsStatus(boolean temp){
      AppsStatus=temp;
  }
   public static boolean getMySQLStatus(){
      return MySQLStatus;
  }
  public static void setMySQLStatus(boolean temp){
      MySQLStatus=temp;
  }   
  public static boolean getMsSQLStatus(){
      return MSSQLStatus;
  }
  public static void setMSSQLStatus(boolean temp){
      MSSQLStatus=temp;
  }   
  public static boolean getFTPStatus(){
      return FTPStatus;
  }
  public static void setFTPStatus(boolean temp){
      FTPStatus=temp;
  }    

    public static class getConnectionType {

        public getConnectionType() {
        }
    }
}
