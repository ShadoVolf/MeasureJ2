/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Login;

import Servers.Apps.Send;
import Servers.MySql.Connect;
import Utils.GetElementsArray;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author dima
 */
public class Auth extends measurej2.Utils.getData{
    
/**
 * Получает данные для роли пользователя по его ID
 * @param UserID
 * @return 
 */   
 public  HashMap getRoleData(String UserID){
     HashMap result= new HashMap();
     if (ConType.equals("HTTP")){
        result  =(HashMap) Send.Data(UserID,"Get_UserRole", Host, Port); 
     }
     return result;
 }  
 
 public static HashMap authBarCode(String BarCode){
     HashMap result = new HashMap();
     HashMap data = new HashMap();
     if (measurej2.Options.Options.getConnectionType().equals("HTTP")){
       String Host=measurej2.Options.Options.getApplication().get("IP").toString();
            int port=Integer.parseInt(measurej2.Options.Options.getApplication().get("Port").toString());
            data.put("BarCode", BarCode);
           result=(HashMap) Send.Data(data,"GetUserLogin", Host, port);
           
     }
         else if(measurej2.Options.Options.getConnectionType().equals("MySQL")) {
            data.put("BarCodeData", BarCode);
            result=KeySearch.getUser(data);
         if (!result.isEmpty()){
             result.put("authorization", true);
         }
         else {
           result.put("authorization", false); 
         }
         }
     if (!result.isEmpty()){
         if (Boolean.parseBoolean(result.get("authorization").toString())){
          LoginData.setUserLogin(result);   
         }
     }
     return result;
 }   
 
  public static HashMap authPassword(String Login,String Password){
     HashMap result = new HashMap();
     HashMap data = new HashMap();
     if (measurej2.Options.Options.getConnectionType().equals("HTTP")){
       String Host=measurej2.Options.Options.getApplication().get("IP").toString();
            int port=Integer.parseInt(measurej2.Options.Options.getApplication().get("Port").toString());
            data.put("Login", Login);
            data.put("Password", Password);
           result=(HashMap) Send.Data(data,"GetUserLogin", Host, port);
           
     }
     else if(measurej2.Options.Options.getConnectionType().equals("MySQL")) {
         data.put("Name", Login);
         data.put("Password", Password);
         result=KeySearch.getUser(data);
         if (!result.isEmpty()){
             result.put("authorization", true);
         }
         else {
           result.put("authorization", false); 
         }
         
     }
     if (!result.isEmpty()){
         if (Boolean.parseBoolean(result.get("authorization").toString())) {
             LoginData.setUserLogin(result);
         }
     }
     
     return result;
 }   
  public static ArrayList getUsersList(){
      ArrayList result= new ArrayList();
      if (measurej2.Options.Options.getConnectionType().equals("HTTP")){
         String Host=measurej2.Options.Options.getApplication().get("IP").toString();
      int port=Integer.parseInt(measurej2.Options.Options.getApplication().get("Port").toString()); 
      Vector temp=(Vector)Send.Data("ListUsers","ListUserPost", Host, port);
      for (int i=0;i<temp.size();i++){
          Vector tt= (Vector)temp.get(i);
          result.add(tt.get(0).toString());
      }
      
      }
      else if(measurej2.Options.Options.getConnectionType().equals("MySQL")) {
          GetElementsArray t = new GetElementsArray("mySql","пользователи");
          HashMap usl =new HashMap();
          usl.put("Sort", "0");
          Vector Fields = new Vector();
          Fields.add("Name");
          try {
              Vector res = t.GetElementsHashMap(usl, null, 0, 0, Connect.Connect(measurej2.Options.Options.getMySQLRead().get("IP").toString()));
              for (Object re : res) {
                  HashMap temp=(HashMap)re;
                  result.add(temp.get("Name").toString());
              }
          } catch (SQLException ex) {
              Logger.getLogger(Auth.class.getName()).log(Level.SEVERE, null, ex);
          }
          
      }
      Collections.sort(result);
      return result;
  }
    
}
