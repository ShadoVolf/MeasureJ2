/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Marker;

import Servers.Apps.Send;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

/**
 *
 * @author dima
 */
public class SaveData {
    private final String ConType;
    private final String Host;
    private final int Port;
    
    public SaveData(){
        ConType=measurej2.Options.Options.getConnectionType();
        Host=measurej2.Options.Options.getApplication().get("IP").toString();
        Port=Integer.parseInt(measurej2.Options.Options.getApplication().get("Port").toString());
        measurej2.Options.Options.getMSSQL().get("IP").toString();  
    }
    
    public void Save(Vector Data){
        if (ConType.equals("HTTP")){
        
         Send.Data(Data,"SetMarker", Host, Port);
        }
    }
    public boolean SaveFiltr(Vector Data){
         boolean result = false;
          if (ConType.equals("HTTP")){
              
              String res=(String)Send.Data(Data,"Save_Marker_Filtr", Host, Port);
              if (res.equals("True")){
                  result=true;
              }
              
          }
       
          return result;
    }
    /**
     * Сохраняет данные в таблицу marker_control
     * @param Data 
     * @return 
     */
    public boolean SaveMarkerControlData(ArrayList Data){
        boolean result = false;
        ArrayList out = new ArrayList();
        if (ConType.equals("HTTP")){
            for (Object row:Data){
                HashMap temp = new HashMap();
                temp.putAll((HashMap)row);
                temp.remove("View");
                out.add(temp);
            }
          result=(Boolean)Send.Data(out,"Save_MarkerControl_Data", Host, Port);

        }
        return result;
    }
}
