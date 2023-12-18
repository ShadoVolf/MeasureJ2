/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Marker;

import Servers.MySql.GetData;
import java.util.HashMap;
import java.util.Vector;
import measurej2.Utils.Utility;

/**
 *
 * @author dima
 */
public class GetMarkerNumbers {
    private final String ConType;
    private final String Host;
    private final int Port;
    private final String MySqlHost;
    private final String Spc;
    private final String Msk;
    public GetMarkerNumbers(String spc,String msk){
       ConType=measurej2.Options.Options.getConnectionType();
        Host=measurej2.Options.Options.getApplication().get("IP").toString();
        Port=Integer.valueOf(measurej2.Options.Options.getApplication().get("Port").toString());
        MySqlHost=measurej2.Options.Options.getMySQLWrite().get("IP").toString();
        Spc=spc;
        Msk=msk;
    }
    private String getSpcSerial(){
       String result="";
       getMarkerData t = new getMarkerData();
       HashMap op=t.getSpcParameters(Spc,Msk);
       HashMap usl= new HashMap();
       if (op.get("ТипРК").toString().equals("хср")){
           usl.put("TypeRK", "хср");
       }
       else if(op.get("ТУ").toString().equals("26")){
           usl.put("TypeRK", "Б");
       }
       else {
           usl.put("TypeRK", "0");
       }
       usl.put("Sort", "0");
       usl.put("Vac",op.get("Поларис").toString());
       usl.put("Otdel",op.get("Участок").toString());
       usl.put("garmonic",op.get("Гармоника").toString());
       Vector Fields = new Vector();
       Fields.addElement("letter");
       GetData t1= new GetData("marker_letter",MySqlHost);
       Vector temp=t1.getArray(usl, Fields);
       HashMap result_1=(HashMap)temp.get(0);
       result=result_1.get("letter").toString();
       return result;
   }
    private  String getLastNumber(){
         String n = "";
           Vector Fields = new Vector();
           Fields.addElement("N");
           Fields.addElement("End");
           HashMap usl = new HashMap();
           usl.put("Sort", "End");
           usl.put("SerialF", getSpcSerial());
           GetData t = new GetData("marker",MySqlHost);
           Vector temp=t.getArray(usl, Fields);
           HashMap res= (HashMap)temp.lastElement();
           n=res.get("End").toString();
        return n;
    }
     public  Vector getNumbers(String N){
         Vector pos = new Vector();
         String firstN = "",lastN = "";
         String Lnold=getLastNumber();
         int Fn,Ln;
         int count=Integer.parseInt(N);
         Fn=Integer.parseInt(Lnold.substring(2,6))+1;
         
         if(Fn+count<9999){
           String ser=Lnold.substring(0,2);
           firstN=Utility.CreateSerNum(ser, Fn);
           Ln=Fn+Integer.parseInt(N)-1;   
            lastN=Utility.CreateSerNum(ser, Ln);          
            }
          else {
                GetData t= new GetData("english",MySqlHost);
                Vector Fields= new Vector();
                Fields.addElement("Letter");
                HashMap usl = new HashMap();
                usl.put("Sort", "index");
                Vector res=t.getArray(usl, Fields);
                String Ser_1=Lnold.substring(1,2);
                String Ser_2="";
                for (int i=0;i<res.size();i++) {
                     HashMap temp= (HashMap)res.get(i);
                     if (temp.get("Letter").toString().equals(Ser_1)){
                         HashMap temp1=(HashMap)res.get(i+1);
                         Ser_2=temp1.get("Letter").toString();
                         break;
                     }   
                } 
             Fn=1;
             String ser=getSpcSerial()+Ser_2;
             firstN=Utility.CreateSerNum(ser, Fn);
             Ln=Fn+count-1;
             lastN=Utility.CreateSerNum(ser, Ln);  
         }
        pos.addElement(firstN);
        pos.addElement(lastN);
        
        return pos;
     }
     public String getNomSpecial(String spcCode){
          String result="NONE";
          Vector Fields = new Vector();
          Fields.addElement("Nomenklatura");
          Fields.addElement("Text");
          HashMap usl = new HashMap();
          usl.put("Sort", "0");
          Nomenklatura.RQ.Data tt1= new Nomenklatura.RQ.Data();
          String spc=tt1.getNomeenklaturaName(spcCode);
          usl.put("Nomenklatura", spc);
          GetData t = new GetData("Marker_Nomenklatura_Special",MySqlHost);
          HashMap res=t.getRow(usl,Fields);
          if (!res.isEmpty()){
              result=res.get("Text").toString();
          }
          
          return result;
      }
   public String getTypeText(String TypeCode){
       String result="";
       Vector Fields = new Vector();
       Fields.addElement("Type");
       Fields.addElement("TypeCode");
       Fields.addElement("Text");
       HashMap usl = new HashMap();
       GetData t = new GetData("Marker_Type_Text",MySqlHost);
       result=t.getElement(TypeCode, "TypeCode", "Text");
       if (result.equals("")){
           getMarkerData t1 = new getMarkerData();
           result=t1.getTypeName(TypeCode);
       }
       return result;
   }
   public  HashMap getOptions_Text(String typeCode, String TU){
         HashMap result =new HashMap();
         Vector Fields = new Vector();
         Fields.addElement("Type");
         Fields.addElement("freq");
         Fields.addElement("cap");
         Fields.addElement("climat");
         Fields.addElement("spcnumber");
         Fields.addElement("DateFormat");
         Fields.addElement("korpus");
         Fields.addElement("KorpusID");
         Fields.addElement("DateFormat");
         Fields.addElement("Dop");
         Fields.addElement("Garmonica");
         Fields.addElement("DateFormat_1");
         HashMap usl = new HashMap();
         usl.put("Sort", "0");
         usl.put("TypeID", typeCode);
         usl.put("TU", TU);
         GetData t = new GetData("marker_text",MySqlHost);
         result=t.getRow(usl, Fields);
        return result;
    }   
   
    public HashMap getOptions_Regime(int KorpusID){
       HashMap result =new HashMap();
       Vector Fields = new Vector();      
            Fields.addElement("scaleX");//0
            Fields.addElement("scaleY");//1
            Fields.addElement("T_power");//2
            Fields.addElement("T_freq");//3
            Fields.addElement("T_speed");//4
            Fields.addElement("font");//5
            Fields.addElement("radius");//6
            Fields.addElement("step");//7
            Fields.addElement("circleType");//8
            Fields.addElement("circleDate");//9
            Fields.addElement("circleN");//10
            Fields.addElement("stepDateY");//11
            Fields.addElement("stepDateX");//12
            Fields.addElement("stepX");//13
            Fields.addElement("circleF");//14
            Fields.addElement("Laser1_Font");//15
            Fields.addElement("Laser2_Font");//16
            Fields.addElement("T_Power_1");//17
            Fields.addElement("T_Speed_1");//18
            Fields.addElement("T_Freq_1");//19
            HashMap usl = new HashMap();
            usl.put("Sort", "0");
            usl.put("KorpusID", KorpusID);
           GetData t = new GetData("marker_regime",MySqlHost);
            result=t.getRow(usl, Fields);
       return result;
   }
   public boolean testNom (){
        boolean result;
                GetData k = new GetData("marker_znak_VP",MySqlHost);
                result=k.isNew(Spc, "Name");
                return result;
                
    }   
}
