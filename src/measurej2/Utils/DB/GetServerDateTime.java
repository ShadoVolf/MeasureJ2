/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Utils.DB;

import Servers.Apps.Send;


/**
 *
 * @author dima
 */
public class GetServerDateTime extends measurej2.Utils.getData{
    
  public  String getDateTime(){
          String result;
           if (ConType.equals("HTTP")){
               result=(String) Send.Data("","getServerDateTime", Host, Port);
           } 
           else {
               return null;
           }
    
          return result;
          
      }  
    
}
