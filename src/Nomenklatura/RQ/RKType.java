/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Nomenklatura.RQ;

import Servers.Apps.Send;
import Servers.MSSql.GetData;
import java.util.HashMap;
import java.util.Vector;
import measurej2.Utils.Utility;

/**
 *
 * @author dima
 */
public class RKType extends measurej2.Utils.getData{
     public Vector getType(){
        Vector result= new Vector();
       if (ConType.equals("HTTP")){
        
        result=(Vector) Send.Data("","GetResonatorTypesM", Host, Port);
        }
        else if(ConType.equals("MySQL")){
          GetData t = new GetData("НомРКНомера",MSHost);
            Vector Fields = new Vector();
            Fields.addElement("Код");
            Fields.addElement("НомерРК");
            HashMap usl = new HashMap();
            usl.put("Sort", "НомерРК");
            result=Utility.getSingleVector(t.getArray(usl, Fields),"НомерРК");
        }
        
        return result;
    }
}
