/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Utils.DB;
import Servers.Apps.Send;
import Servers.MySql.GetData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;
import measurej2.Utils.Utility;
/**
 *
 * @author dima
 */
public class Read extends ConectionDB{

    public Read(String Table) {
        super(Table);
    }
    
   public String Read(String Value, String Field, String resultField){
        String result = "";
        if (ConnectionType.equals("HTTP")){
            HashMap data = new HashMap();
            data.put("DB", "mySql");
            data.put("Table", table);
            data.put("Field", Field);
            data.put("Value", Value);
            data.put("resultField", resultField);
           result=(String) Send.Data(data,"ReadElement", Host, port);
        }
        else if(ConnectionType.equals("mySql")){
                Servers.MySql.GetData re = new Servers.MySql.GetData(table,MySQL_IP);
                result=re.getElement(Value, Field, resultField); 
        }
        
        return result;
   }
   public HashMap Read(HashMap usl,Vector Fields,String N){
       HashMap result= new HashMap();
       Vector res= Read(usl,Fields);
       if (!res.isEmpty()){
           if (res.size()>0){
               result=Utility.Vector_To_HashMap(res, N);
           }
       }
       
       return result;
   }
   public Vector Read(HashMap usl,Vector Fields){
     
       Vector res= new Vector();
 
       if (ConnectionType.equals("HTTP")){
           HashMap data = new HashMap();
       data.put("DB", "mySql");
       data.put("Table", table);
       data.put("USL", usl);
       data.put("Fields", Fields);
       res= (Vector)Send.Data(data,"ReadTable", Host, port);
       
       }
       else if(ConnectionType.equals("mySql")){
               Servers.MySql.GetData re = new Servers.MySql.GetData(table,MySQL_IP);
               res=re.getArray(usl, Fields);
           
       }
       return res;
   }
   /**
    * Получает таблицу с заданнными полями и условиями из БД
    * @param usl условия
    * @param Fields список полей
    * @param Limit количество записей
    * @return 
    */
   public ArrayList Read (HashMap usl, List Fields, int Limit){
       var result= new ArrayList();
       if (ConnectionType.equals("HTTP")){
           HashMap data = new HashMap();
       data.put("DB", "mySql");
       data.put("Table", table);
       if (usl!=null){
            data.put("USL", usl);
       }
       if (Fields!=null){
            data.put("Fields", Fields);
       }
       data.put("Limit", Limit);
       result= (ArrayList)Send.Data(data,"ReadList", Host, port);
       
       }
       else if(ConnectionType.equals("mySql")){
               Servers.MySql.GetData re = new Servers.MySql.GetData(table,MySQL_IP);
               result=re.getList(usl, Fields);
           
       }
       return result;
   }
   /**
    * Получает таблицу с не повторяещимися данными
    * @param usl условия
    * @param Field 
    * @return 
    */
   public ArrayList ReadDistinct(HashMap usl,String Field){
       ArrayList result=null;
        if (ConnectionType.equals("HTTP")){
          HashMap data = new HashMap();
           data.put("DB", "mySql");
          data.put("Table", table);
          data.put("Field", Field);
          if (usl==null){
              usl = new HashMap();
              usl.put("Sort", "0");
          }
          else {
              if (!usl.containsKey("Sort")){
                 usl.put("Sort", "0"); 
              }
          }
          data.put("USL", usl); 
            Vector res=(Vector)Send.Data(data,"ReadTableDistinct", Host, port);
            result = new ArrayList(res);
       
        }
        else if(ConnectionType.equals("mySql")){

               GetData g1 = new GetData(table,MySQL_IP);
               result=g1.getArrayDistinct(usl, Field);           
        }
       return result;
   }
  
  
   
   public Integer Count(String Field,String usl){
       Integer result = null;
        if (ConnectionType.equals("HTTP")){
               HashMap data = new HashMap();
       data.put("DB", "mySql");
       data.put("Table", table);
       data.put("usl_Field", Field);
       data.put("usl_Value", usl); 
       String res=Send.Data(data,"ReadCount", Host, port).toString();
       result=Integer.parseInt(res);
       
        }
        else if(ConnectionType.equals("mySql")){

               Servers.MySql.GetData t= new Servers.MySql.GetData(table,MySQL_IP);
               result=t.getCount(Field, Field, usl);
        } 
       return result;
   }

}
