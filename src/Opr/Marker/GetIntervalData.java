/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Marker;

import Servers.Apps.Send;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author dima
 */
public class GetIntervalData extends measurej2.Utils.getData{
    
  public  List getPsiCodes(String Msk){
      ArrayList result= new ArrayList();
       if (ConType.equals("HTTP")){
           result=(ArrayList)Send.Data(Msk, "GetPsiCodes", Host, Port);
       }
      
      return result;
  }   
  public String getPsiCount(String Code){
      String result = "0";
       if (ConType.equals("HTTP")){
           int temp=(Integer)Send.Data(Code, "GetPsiCodeCount", Host, Port);
           result=String.valueOf(temp);
       }
      return result;
  }  
  
  public String getIntervalType(String Code){
      String result = "0";
       if (ConType.equals("HTTP")){
           result=(String)Send.Data(Code, "getIntervalType", Host, Port);
       }
      return result;   
  }
    
}
