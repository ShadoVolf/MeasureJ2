/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Delivery.VP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import measurej2.Utils.Forms.warningMesFrame;
import measurej2.Utils.Utility;

/**
 *
 * @author dima
 */
public class MskJoin {
   public String Name;
   public String Code;
   public String NomenklaturaName;
   public String NomenklaturaCode;
   public int MarkerID;
   public HashMap Marker_Numbers;
   public ArrayList Psi_Numbers;
   public HashMap Protokols;
   
   public MskJoin(){
       Protokols= new HashMap();
      Marker_Numbers= new HashMap();
      Psi_Numbers= new ArrayList();
   }
   public boolean isMskJoin(){
       boolean result;
       if (Marker_Numbers.size()>0){
           result=true;
       }
       else {
           result=false;
       }
       return result;
   }
   
   public boolean setProtokol(String Type, Protokol P){
       boolean result=true;
     if (Protokols.containsKey("ТЧХ") || Type.equals("ТЧХ")){
         
         boolean test=false;
           if (Protokols.containsKey("ТЧХ")){
                 HashMap t=(HashMap)Protokols.get("ТЧХ");
                 if (t.size()>0){
                     test=true;
                 }   
           }
           else if(Type.equals("ТЧХ")){
               test=true;
           }
        if (test){ 
          if (Protokols.containsKey(Type)){
              HashMap temp =(HashMap)Protokols.get(Type);
                  if (temp.containsKey(P.getID())){
                     result=false;
                  }
                  temp.put(P.getID(), P);
             }
             else {
                   HashMap temp = new HashMap();
                   temp.put(P.getID(), P);
                      Protokols.put(Type, temp);
                 }
             if (P.getNumbers().size()>0){
                   setNumbers(P.getNumbers(),Type);
                 }
        }
        else {
            warningMesFrame mes = new warningMesFrame();
         String[] text = new String[1];
         text[0]="Добавьте протокол ТЧХ для начала ввода.";
         mes.setText(text);
         mes.setLocationRelativeTo(null);
         mes.setVisible(true);  
         result=false;
        }
     }
     else {
         warningMesFrame mes = new warningMesFrame();
         String[] text = new String[1];
         text[0]="Добавьте протокол ТЧХ для начала ввода.";
         mes.setText(text);
         mes.setLocationRelativeTo(null);
         mes.setVisible(true);  
         result=false;
     }
       return result;
   }
   public boolean Refresh(){
       Psi_Numbers.clear();
       boolean result=true;
       if (Protokols.size()>0){
           if (Protokols.containsKey("ТЧХ")){
               HashMap TCH= (HashMap)Protokols.get("ТЧХ");
                if (TCH.size()>0){
                    Iterator it=TCH.entrySet().iterator();
                    while (it.hasNext()){
                        Map.Entry entry =(Map.Entry) it.next();
                        Protokol pr=(Protokol)entry.getValue();
                        setNumbers(pr.getNumbers(),"ТЧХ");
                    }
                }
                else {
                    result=false;
                }
             Iterator it1=Protokols.entrySet().iterator();
              while (it1.hasNext()){
                  Map.Entry entry1 =(Map.Entry) it1.next();
                  String key=entry1.getKey().toString();
                  HashMap value=(HashMap)entry1.getValue();
                  if (!key.equals("ТЧХ")){
                      Iterator it=value.entrySet().iterator();
                      while (it.hasNext()){
                          Map.Entry entry =(Map.Entry) it.next();
                          Protokol pr=(Protokol)entry.getValue();
                          setNumbers(pr.getNumbers(),key);
                      }
                  }
                          
              }  
           }
         
       }
       return result;
   }
   
   public void delProtokol(String Type, String ID){
       if (Protokols.containsKey(Type)){
           HashMap temp=(HashMap)Protokols.get(Type);
            if (temp.containsKey(ID)){
                temp.remove(ID);
            }
       }
   }
   private void setNumbers(ArrayList Numbers,String Type){
       if(!testNumbers(Numbers)){
           warningMesFrame war = new warningMesFrame();
           String[] test = new String[1];
           test[0]="Номера в протоколе не совпадают с номерами МСК!!!";
           war.setText(test);
           war.setLocationRelativeTo(null);
           war.setVisible(true);
       }    
       if (Psi_Numbers.size()>0){
           if (Type.equals("ТЧХ")){
               Numbers.removeAll(Psi_Numbers);
               Psi_Numbers.addAll(Numbers);
           }
           else {
             Psi_Numbers.retainAll(Numbers);
           }
       }
       else {
           Psi_Numbers.addAll(Numbers);
       }
   }
   private boolean testNumbers(ArrayList Numbers){
       boolean result=true;
       Iterator it=Numbers.iterator();
       String Serial;
       String Begin;
       String End;
       if (Marker_Numbers.get("Begin").toString().length()>5){
       Serial=Marker_Numbers.get("Begin").toString().substring(0,2);
       Begin =Marker_Numbers.get("Begin").toString().substring(2,Marker_Numbers.get("Begin").toString().length());
       End =Marker_Numbers.get("End").toString().substring(2,Marker_Numbers.get("End").toString().length());
       }
       else {
         Serial="";  
         Begin =Marker_Numbers.get("Begin").toString().substring(2,Marker_Numbers.get("Begin").toString().length());
         End =Marker_Numbers.get("End").toString().substring(2,Marker_Numbers.get("End").toString().length());  
         
       }
       int begin=Integer.parseInt(Begin);
       int end=Integer.parseInt(End);
       while (it.hasNext()){
           boolean g=true;
           String temp=(String)it.next();
           if (temp.length()>5){
               String tempSerial=temp.substring(0,2);
               if (!tempSerial.equals(Serial)){
                   result=false;
                   g=false;
               }
               int N=Integer.parseInt(temp.substring(2,temp.length()));
               if (N<begin & N>end){
                   result=false;
                   g=false;
               }
               if (!g){
                   it.remove();
               }   
           }
       }
       return result;
   }
   public void MSK_Load(String MSK,String NomCode){
       MSK.RQ.Data f = new MSK.RQ.Data();
       if (MSK.contains("-")){
           Name=MSK;  
           Code=f.getMskCode(MSK);
       }
       else {
          Code=MSK;
          Name=f.getMskReal(Code);
       }
     HashMap Data= f.getMskOptions(Name);
     if (Data.size()>0){
         if (NomCode.equals("")){
             NomenklaturaCode=Data.get("КодНоменклатуры").toString();
             Nomenklatura.RQ.Data rr = new Nomenklatura.RQ.Data();
             NomenklaturaName=rr.getNomeenklaturaName(NomenklaturaCode);
         }
             MSK.PSI.Data h = new MSK.PSI.Data();
     
     HashMap Marker=h.getMarkerID(Name);
     if (Marker.size()>0){
        MarkerID=Integer.parseInt(Marker.get("N").toString());
        Marker_Numbers.put("Begin",Marker.get("Begin").toString());
        Marker_Numbers.put("End",Marker.get("End").toString());
        HashMap mskJoinData= h.getMskJoinData(Code, NomenklaturaCode);
        
            if (mskJoinData.size()>0){
                Psi_Numbers=Utility.getListFromString(mskJoinData.get("PSI_Numbers").toString());
                Iterator itr = h.getProtokolFields().iterator();
                    while (itr.hasNext()){
                        String key=(String)itr.next();
                        ArrayList tempd=Utility.getListFromString(mskJoinData.get(key).toString());
                                Iterator it=tempd.iterator();
                                while (it.hasNext()){
                                    String pr_ID=it.next().toString();
                                    if (!pr_ID.equals("")){
                                         HashMap temp;
                                              if (Protokols.containsKey(h.getType(key))){
                                                  temp = (HashMap)Protokols.get(h.getType(key));
                                              }
                                              else {
                                                    temp= new HashMap();
                                                     Protokols.put(h.getType(key), temp);
                                                 }
                                    
                                            Protokol pr= new Protokol(pr_ID,h.getType(key));
                                            temp.put(pr_ID, pr);
                                    }
                                }
                            
                    }
       
            }
     }
     else {
       warningMesFrame mes = new warningMesFrame();
         String[] text = new String[1];
         text[0]="Нет данных маркировки на МСК";
         mes.setText(text);
         mes.setLocationRelativeTo(null);
         mes.setVisible(true);  
     }
     }
     else {
         warningMesFrame mes = new warningMesFrame();
         String[] text = new String[1];
         text[0]="МСК с данным номером отсутствует!!";
         mes.setText(text);
         mes.setLocationRelativeTo(null);
         mes.setVisible(true);
     }
     
   }
   public void setNomenklatura(String Name,String Code){
      NomenklaturaName=Name;
      NomenklaturaCode=Code;
   }
   private String ProtokolToString(String Type){
       String result="";
       if (Protokols.containsKey(Type)){
           HashMap temp=(HashMap)Protokols.get(Type);
           result=Utility.HashMapKeyToString(temp);
       }
       return result;
   }
   private String MarkerNumbersToString(){
       String result="";
       result=Marker_Numbers.get("Begin").toString()+"..."+Marker_Numbers.get("End").toString();
       return result;
   }
   public boolean Save(){
       boolean result=false;
       MSK.PSI.Data tt = new MSK.PSI.Data();  
       result=tt.SaveMskJoin(getHashMap());
       
       return result;
   }

   public void Delete(){
       MSK.PSI.Data tt = new MSK.PSI.Data();
       tt.DeleteMskJoin(getHashMap());
   }
       private HashMap getHashMap(){
      HashMap data = new HashMap();
       data.put("Msk_ID", Code);
       data.put("Msk_Name", Name);
       data.put("Psi_protokol_ID", ProtokolToString("ТЧХ"));
       data.put("Psi_protokol_ID_F", ProtokolToString("Настройка"));
       data.put("Vp_protokol_ID", ProtokolToString("VP"));
       data.put("Phaze_Noise_Protokol_ID", ProtokolToString("PH"));
       data.put("Old_protokol _ID", ProtokolToString("Old"));
       data.put("Marker_ID", MarkerID);
       data.put("MSK_NOM_ID", NomenklaturaCode);
       data.put("PSI_Numbers", Utility.ArrayToString(Psi_Numbers," "));
       data.put("Marker_Numbers", MarkerNumbersToString());
       return data;
   }
}
