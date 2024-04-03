/*
 * Класс для работы с данными МСК базы данных Coordinator
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MSK.PSI;

import Servers.Apps.Send;
import Servers.MySql.GetData;
import Servers.MySql.SetData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Vector;
import measurej2.Utils.Forms.warningMesFrame;

/**
 *
 * @author dima
 */
public class Data extends measurej2.Utils.getData{
    
    private ArrayList MskJoinProtokolFields;
    private Vector PHFields;
    private Vector PSIFields;
    private Vector VPFields;
    private final String[] temp;
    private final String[] temp1;
    private final String[] temp2;
    private final String[] temp3;
    private HashMap Types;

    public Data() {
        this.temp = new String[]{"Psi_protokol_ID","Psi_protokol_ID_F","Vp_protokol_ID","Phaze_Noise_Protokol_ID","Old_protokol _ID"};
        this.temp3 = new String[]{"ТЧХ","Настройка","VP","PH","Old"};
        this.temp2 = new String[]{"N","MSK","Measure_ID","Spc","Status","intervalgf"};
        this.temp1 = new String[]{"N","MSK","Measure_ID","Spc","Status"};
        Types=getType();
    }
    public ArrayList getProtokolFields(){
        MskJoinProtokolFields= new ArrayList(Arrays.asList(temp)); 
        return MskJoinProtokolFields;
    }
    public HashMap getType(){
        HashMap result= new HashMap();
        for (int i=0;i<5;i++){
            result.put(temp[i], temp3[i]);
        }
        return result;
    }
    public String getType(String ID){
        return Types.get(ID).toString();
    }

    /**
     *
     * @param MSK -Номер МСК
     * @return Возвращает данные МСК из таблицы маркировки
     */
    public HashMap getMarkerID(String MSK){
        HashMap result= new HashMap();
        GetData t1= new GetData("marker",MySqlHost);
        HashMap usl= new HashMap();
        usl.put("Sort", "0");
        usl.put("MSK", MSK);
        Vector Fields = new Vector();
        Fields.addElement("N");
        Fields.addElement("MSK");
        Fields.addElement("Begin");
        Fields.addElement("End");
        result=t1.getRow(usl, Fields);
        return result;
    } 

    /**
     *
     * @param N - Номер резонатора
     * @return Возвращает значение МСК по БД маркировки для данного номера резонатора
     */
    public String getMskfromMarker(String N){
        String result = null;
           if (ConType.equals("HTTP")){
               
               Vector temp=(Vector) Send.Data(N,"Search", Host, Port);
               if (temp.size()>1){
                   Vector res_tem=(Vector)temp.get(1);
                   result=res_tem.get(1).toString();
               }
           } 
        return result;
    }
    /**
     * Возвращает поле примечаний для задданой мск используя таблицу на сервере mysql
     * @param msk
     * @return 
     */
    public String getMskNote(String msk){
        String result = null;
        GetData t = new GetData("msk_rk",MySqlHost);
        HashMap usl = new HashMap();
        usl.put("Sort", "0");
        usl.put("мскРеал", msk);
        Vector Fields = new Vector();
        Fields.add("Note");
        HashMap temp =  t.getRow(usl, Fields);
        if (temp!=null){
            if (temp.containsKey("Note")){
                if (temp.get("Note")!=null){
                    result = temp.get("Note").toString();
                }
                else {
                    result = null;
                }
            }
        }
        return result;
    }

     /**
     *
     * @param Number Номер резонатора
     * @param End_Number
     * @return Возвращает ID замера ПСИ а также его МСК и Спецификацию
     */
    public HashMap getMeasureIDByNumber(String Number, String End_Number){
        HashMap result = new HashMap();
        GetData t1= new GetData("psidata",MySqlHost);
        HashMap usl= new HashMap();
        String SerialN = Number.substring(0,2);
        String BeginStr = Number.substring(2);
        String EndStr = End_Number.substring(2);
        ArrayList Fields = new ArrayList(Arrays.asList(this.temp1));
        for (int i = Integer.parseInt(BeginStr); i <= Integer.parseInt(EndStr); i++){
            String new_serial;
          if (i<10){
            new_serial = SerialN+"000"+  String.valueOf(i);
          }
          else if(i>=10 & i< 100){
             new_serial = SerialN+"00"+  String.valueOf(i); 
          }
          else if(i>=100 & i<1000){
              new_serial = SerialN+"0"+  String.valueOf(i); 
          }
          else {
            new_serial = SerialN+ String.valueOf(i);   
          }
            usl.put("N", new_serial);
            ArrayList psi_result = t1.getList(usl, Fields);
                for (Object row:psi_result){
                   HashMap data= (HashMap)row; 
                   if (data.get("Measure_ID")!=null){
                        if (!result.containsKey(data.get("Measure_ID").toString())){
                             result.put(data.get("Measure_ID").toString(), data);
                        }
                   }   
                }
        }
        return result;
    }
    
   
    public HashMap getProtokoOldlData(String ID){
        HashMap result = new HashMap();
          GetData t1= new GetData("psidata",MySqlHost);
        HashMap usl= new HashMap();
        usl.put("Old_ID", ID);
        usl.put("Sort", "N");
        Vector Fields = new Vector();
        Fields.addElement("N");
        Fields.addElement("MSK");
        Fields.addElement("Spc");
        Fields.addElement("Status"); 
        Vector temp=t1.getArray(usl, Fields);
        if (temp!=null){
        ArrayList Numbers = new ArrayList();    
        HashMap temp1= (HashMap)temp.get(0);
        result.put("Count", temp.size());
        result.put("Spc", temp1.get("Spc").toString());
        result.put("Begin", temp1.get("N").toString());
        String end = null;
        int countGood=0;
        int countBad=0;
        Iterator it= temp.iterator();
        while (it.hasNext()){
            HashMap data= (HashMap)it.next();
            end=data.get("N").toString();
            if (data.get("Status").toString().equals("Годен")){
                countGood++;
                Numbers.add(data.get("N").toString());
            }
            else {
                countBad++;
            }
            
        }
        result.put("GoodNumbers", Numbers);
        result.put("End", end);
        result.put("Good", countGood);
        result.put("Bad", countBad);
        result.put("ID", ID);
        }
        else {
            ErrorMesssage();
        }
        return result; 
    }
    public HashMap getProtokoPHlData(String ID){
       HashMap result = new HashMap();
          GetData t1= new GetData("Phaze_Noise",MySqlHost);
        HashMap usl= new HashMap();
        usl.put("MeasureID", ID);
        usl.put("Sort", "N");
       Vector Fields = new Vector();
        Fields.addElement("N");
        Fields.addElement("MSK");
        Fields.addElement("MeasureID");
        Fields.addElement("Spc");
        Fields.addElement("Status"); 
        Vector temp=t1.getArray(usl, Fields);
        if (temp!=null){
        ArrayList Numbers = new ArrayList();    
        HashMap temp1= (HashMap)temp.get(0);
        result.put("Count", temp.size());
        result.put("Spc", temp1.get("Spc").toString());
        result.put("Begin", temp1.get("N").toString());
        String end = null;
        //int countGood=0;
        //int countBad=0;
        Iterator it= temp.iterator();
        while (it.hasNext()){
            HashMap data= (HashMap)it.next();
            end=data.get("N").toString();
            Numbers.add(data.get("N").toString());
           /* if (data.get("Status")!=null){
                if (data.get("Status").toString().equals("Годен")){
                // countGood++;
                 
                }
            }
            
            else {
                //countBad++;
            }    
         */
        }
        result.put("GoodNumbers", Numbers);
        result.put("End", end);
        result.put("Good", temp.size());
        result.put("Bad", "0");
        result.put("ID", ID);
        }
        else {
            ErrorMesssage();
        }
        return result;
    }
    public HashMap getProtokolData(String ID){
        HashMap result = new HashMap();
          GetData t1= new GetData("psidata",MySqlHost);
        HashMap usl= new HashMap();
        usl.put("Measure_ID", ID);
        usl.put("Sort", "N");
        Vector Fields = new Vector();
        Fields.addElement("N");
        Fields.addElement("MSK");
        Fields.addElement("intervalgf");
        Fields.addElement("Spc");
        Fields.addElement("Status"); 
        Vector temp=t1.getArray(usl, Fields);
        if (temp!=null){
        ArrayList Numbers = new ArrayList();    
        HashMap temp1= (HashMap)temp.get(0);
        result.put("Count", temp.size());
        result.put("Spc", temp1.get("Spc").toString());
        result.put("Temp", temp1.get("intervalgf").toString());
        result.put("Begin", temp1.get("N").toString());
        String end = null;
        int countGood=0;
        int countBad=0;
        Iterator it= temp.iterator();
        while (it.hasNext()){
            HashMap data= (HashMap)it.next();
            end=data.get("N").toString();
            if (data.get("Status").toString().equals("Годен")){
                countGood++;
                Numbers.add(data.get("N").toString());
            }
            else {
                countBad++;
            }
            
        }
        result.put("GoodNumbers", Numbers);
        result.put("End", end);
        result.put("Good", countGood);
        result.put("Bad", countBad);
        result.put("ID", ID);
        }
        else {
            ErrorMesssage();
        }
        return result;
    }
    public HashMap getProtokolVPData(String ID){
        HashMap result = new HashMap();
        String ProtokolType="802";
        if (ID.length()>8){
            ProtokolType=ID.substring(0,3);
            ID=ID.substring(3);   
        }
        if (ProtokolType.equals("801") || ProtokolType.equals("802")){
              GetData t1= new GetData("psi_protokol_archive",MySqlHost);
              HashMap usl= new HashMap();
              usl.put("Measure_Protokol_ID", ID);
              usl.put("Sort", "N");
              Vector Fields = new Vector();
              Fields.addElement("N");
              Fields.addElement("MSK");
              Fields.addElement("Intervalfg");
              Fields.addElement("Spc");; 
              Vector temp=t1.getArray(usl, Fields);
                 if (temp!=null){
                        ArrayList Numbers = new ArrayList();    
                        HashMap temp1= (HashMap)temp.get(0);
                        result.put("Count", temp.size());
                        result.put("Spc", temp1.get("Spc").toString());
                        result.put("Temp", temp1.get("Intervalfg").toString());
                        result.put("Begin", temp1.get("N").toString());
                        Iterator it= temp.iterator();
                        String end = null;
                            while (it.hasNext()){                              
                                HashMap data= (HashMap)it.next();
                                end=data.get("N").toString();
                                Numbers.add(data.get("N").toString());
                                  }
        result.put("GoodNumbers", Numbers);
        result.put("End", end);
        result.put("Good", temp.size());
        result.put("Bad", "0");
        result.put("ID", ID);
        }
        }
        else {
            ErrorMesssage();
        }
        return result; 
        
    }
    private void ErrorMesssage(){
              warningMesFrame mes = new warningMesFrame();
             String[] text = new String[1];
             text[0]="Неверный тип протокола";
             mes.setText(text);
             mes.setLocationRelativeTo(null);
             mes.setVisible(true);
    }
    public boolean SaveMskJoin(HashMap data){
        boolean result= false;
        if (ConType.equals("HTTP")){
            Send.Data(data,"SaveMskJoin", Host, Port);
        }
        
        return result;
    }
    public boolean SaveLot(HashMap data,boolean New){
        boolean result= false;
        if (ConType.equals("HTTP")){
            if (New){
                Send.Data(data,"SaveLot", Host, Port);
            }
            else {
                Send.Data(data,"UpdateLot", Host, Port);
            }
        }
        return result;
    }
    
    public boolean DeleteMskJoin(HashMap data){
        boolean result= false;
        if (ConType.equals("HTTP")){
            Send.Data(data,"DeleteMskJoin", Host, Port);
        }
        
        return result;
    }
    public HashMap getMskJoinData(String Msk_ID, String Nom_ID){
        HashMap result= new HashMap();
         GetData t1= new GetData("MSK_Join",MySqlHost);
        HashMap usl= new HashMap();
        usl.put("Sort", "0");
        usl.put("Msk_ID", Msk_ID);
        usl.put("MSK_NOM_ID", Nom_ID);
        Vector Fields = new Vector();
        Fields.addElement("Psi_protokol_ID");
        Fields.addElement("Psi_protokol_ID_F");
        Fields.addElement("Vp_protokol_ID");
        Fields.addElement("Phaze_Noise_Protokol_ID");
        Fields.addElement("Old_protokol _ID");
        Fields.addElement("MSK_NOM_ID");
        Fields.addElement("Marker_ID");
        Fields.addElement("Msk_ID");
        Fields.addElement("Msk_Name");
        Fields.addElement("PSI_Numbers");
        Fields.addElement("Marker_Numbers");
        result=t1.getRow(usl, Fields);
        
        return result;
    }
    public Vector getMskJoin(String Msk_ID){
        GetData t1= new GetData("MSK_Join",MySqlHost);
        HashMap usl= new HashMap();
        usl.put("Sort", "0");
        usl.put("Msk_ID", Msk_ID); 
        Vector Fields = new Vector();
        Fields.addElement("MSK_NOM_ID");
        Fields.addElement("Msk_ID");
        Fields.addElement("Msk_Name");
        Fields.addElement("PSI_Numbers");
        Vector result=t1.getArray(usl, Fields);
        return result;
    } 
    // Обновляет данные в таблице psi в заданном поле Field
     public void UpdatePsiData(String Field, ArrayList Data){
         Iterator it= Data.iterator();
         while (it.hasNext()){
             HashMap temp_1= (HashMap)it.next();
             HashMap usl= new HashMap();
             usl.put("N", temp_1.get("N").toString());
             usl.put("Measure_ID", temp_1.get("Measure_ID").toString());
             HashMap data = new HashMap();
             if (temp_1.get(Field)!=null){
                 if (!temp_1.get(Field).toString().isBlank()){
                    data.put(Field, temp_1.get(Field)); 
                 }
                 else {
                   data.put(Field, "0");  
                 }
             }
             else{
                data.put(Field, "0");  
             }
             
             SetData s= new SetData("psidata",MySqlHost);
             s.Update(usl, data);
         }
         
     }
}
