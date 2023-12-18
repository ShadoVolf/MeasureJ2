/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Marker;

import Servers.Apps.Send;
import Servers.MSSql.GetData;
import java.awt.Image;
import measurej2.Utils.Utils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Vector;
import measurej2.Utils.Utility;

/**
 *
 * @author dima
 */
public class getMarkerData extends measurej2.Utils.getData {  

    public boolean delRow(String TableType,Vector str){
     boolean result=false;
     if (ConType.equals("HTTP")){
        
        String temp =(String) Send.Data(str,"DelRowMarker", Host, Port);
        if (temp.endsWith("Success")){
            result=true;
            
        }
        
        }
     
     return result;
 }
    public Vector getNumbers(String Spc, String Count, String Msk){
        
        Vector result= new Vector();
        int count=Integer.valueOf(Count);
        if (count>=1){
          if (ConType.equals("HTTP")){  
            Vector temp = new Vector();
          temp.addElement(Spc);
          temp.addElement(Count);
          temp.addElement(Msk);
          result=(Vector)Send.Data(temp, "GetMarkerNumbers", Host, Port);
          }
          else if(ConType.equals("MySQL")){
             GetMarkerNumbers tt = new GetMarkerNumbers(Spc,Msk);
             result=tt.getNumbers(Count);
          }
        }
        
        return result;
    }
    public Image getView(String Spc, String Type){
        Image result = null;
        if (ConType.equals("HTTP")){
             Vector temp= new Vector(2);
             temp.addElement(Spc);
             temp.addElement(Type);
             result=Send.Image(temp, "GetFiltrCH", Host, Port);
         }
        return result;
    }
/**
 * Возвращает данные для контрольной таблицы
 * @param Status
 * @return 
 */
    public ArrayList getControlTableData(boolean Status){
        ArrayList result = new ArrayList();
        if (ConType.equals("HTTP")){
            
            result=(ArrayList) Send.Data(Status, "Get_MarkerControl_Data", Host, Port);
            
        }
        
        
        return result;
    }
    public Vector getText(String Msk){
        Vector result= new Vector();
        String text1,text;
        text1="";
        if (ConType.equals("HTTP")){
            
            result=(Vector) Send.Data(Msk,"GetText", Host, Port);
        }
        else if(ConType.equals("MySQL")){
            MSK.RQ.Data ft = new MSK.RQ.Data();
           HashMap mskOptions=ft.getMskOptions(Msk);
           String NomKod=mskOptions.get("КодНоменклатуры").toString();
           HashMap NomOptions=getNomOptions(NomKod);
           Nomenklatura.RQ.Data fft1= new Nomenklatura.RQ.Data();
           String NomName=fft1.getNomeenklaturaName(NomKod);
            GetMarkerNumbers t= new GetMarkerNumbers(NomName,Msk);
            String nomS="NONE";
            String freqLetter;
            String TU=NomOptions.get("ТУ").toString();
            
            String TypeCode=NomOptions.get("РКНомер").toString();
            HashMap MarkerOptions=t.getOptions_Text(TypeCode, TU);
          Integer isType=Integer.parseInt(MarkerOptions.get("Type").toString());
          if (isType>0){
              nomS=t.getNomSpecial(NomKod);
             if (nomS.equals("NONE")){
              text1=t.getTypeText(TypeCode);
            }  
             else {
                 text1=nomS;
             }
          }
          
          Integer isKorpus=Integer.parseInt(MarkerOptions.get("korpus").toString());      
          String KorpusSql;
          double freq=Double.valueOf(NomOptions.get("частота").toString());
          String freqt=Utility.changetype(freq);
           if(isKorpus>0){
               String korpus=NomOptions.get("Корпус").toString();
               String korpusID=MarkerOptions.get("KorpusID").toString();
             if(Integer.parseInt(korpusID)>0){
              KorpusSql=korpusID;   
            }
            else {
             KorpusSql=korpus;    
            }
            KorpusSql=getKorpusName(KorpusSql); 
            text1=text1+KorpusSql+"-"+freqt;
           }
           if (Integer.parseInt(NomOptions.get("Гармоника").toString())>1){
                          freqt=Utils.FreqToMhz(freqt);
                          freqLetter="М";
                          
                          
             }
           else {
              freqLetter="K"; 
           }
            if (TypeCode.equals("38")){
             freqt= Utils.addNullsToFreq(freqt); 
           }
               
           Integer isDop =Integer.parseInt(MarkerOptions.get("Dop").toString());
           if (isDop>0){
               text=freqt +freqLetter+"-"+geDopName(NomOptions.get("Дополнение").toString()); 
           }
           else {
               text=freqt +freqLetter;
           }
           if (TypeCode.equals("117")){
                      if (NomOptions.get("текстМаркировки").toString().equals("0")||NomOptions.get("текстМаркировки").toString().equals("")){
                          text=Utils.FreqKodFormat(mskOptions.get("примечания").toString());
                      }
                      else {
                      text=Utils.FreqKodFormat(NomOptions.get("текстМаркировки").toString());
                      }
                      
                  }
            String Cn=Utility.changetype(Double.valueOf(NomOptions.get("Емкость").toString()));
            String cp=Utility.changetype(Double.valueOf(mskOptions.get("НагрузочнаяЕмкость").toString())); 
           if(Integer.parseInt(MarkerOptions.get("cap").toString())>0 & (Float.parseFloat(cp)>0 || Float.parseFloat(Cn)>0)){
            text=text+"-П";
            }
            if(Integer.parseInt(MarkerOptions.get("Garmonica").toString())>0){
                text=text+"/"+NomOptions.get("Гармоника").toString();
            }
            if(Integer.parseInt(MarkerOptions.get("climat").toString())>0 & Integer.parseInt(NomOptions.get("Всеклиматические").toString())>1){
            text=text+"-В";
            } 
         
            if (NomKod.equals("101")||NomKod.equals("1038") || NomKod.equals("2338") ){
                text="Г-"+text;
            }
            if(Integer.parseInt(MarkerOptions.get("spcnumber").toString())>0){
                if (isType>0){
                     if (NomOptions.get("НомерСпецификации").toString()!=null & !NomOptions.get("НомерСпецификации").toString().equals("0")){
                          text1=text1+"-"+NomOptions.get("НомерСпецификации").toString();
                                 }
                }
            } 
            if (!nomS.equals("NONE")){
           result.addElement(text1);
           result.addElement(text);
            }
         else 
         {
           result.addElement(text);
            result.addElement(text1);  
         }
        }
        return result;
    }
      public HashMap getNomOptions(String spcCode){
     HashMap data= new HashMap();
     GetData t = new GetData("Номенклатура",MSHost);
     Vector fields = new Vector();
     fields.addElement("Гармоника");
     fields.addElement("Участок");
     fields.addElement("Дополнение");
     fields.addElement("ТУ");
     fields.addElement("РКНомер");
     fields.addElement("Корпус");
     fields.addElement("частота");
     fields.addElement("НомерСпецификации");
     fields.addElement("наименование");
     fields.addElement("Гармоника");
     fields.addElement("Всеклиматические");
     fields.addElement("Емкость");
     fields.addElement("текстМаркировки");
     fields.addElement("ПМИ");
     fields.addElement("ТипРК");
     HashMap usl = new HashMap();
     usl.put("Sort", "0");
     usl.put("номенклатура", spcCode);  
     data=t.getRow(usl, fields);
     return data;
 }
      
       public Vector getFiltrTypes(){
           Vector temp = new Vector();
           if (ConType.equals("HTTP")){
               temp=(Vector)Send.Data("","Get_Filtr_Types",Host, Port);
           }
           return temp;
       }
       public ArrayList getFiltrNom(String type){
           ArrayList data = new ArrayList();
           if (ConType.equals("HTTP")){
               data=new ArrayList((Vector)Send.Data(type,"Get_Filtr_Nom",Host, Port));
           }
          return data; 
       }
       public ArrayList getFiltrNomDops(String Nom){
           ArrayList data = new ArrayList();
            if (ConType.equals("HTTP")){
               data=new ArrayList((Vector)Send.Data(Nom,"Get_Nom_Filtr_Dop",Host, Port));
           }
           return data;
       }
       public String getFiltrStatus(String Spc){
           String result="";
            if (ConType.equals("HTTP")){
               String temp=(String)Send.Data(Spc,"GetFiltrNomStatus",Host, Port);
               if (temp.equals("2")){
                   result="Опытные";
               }
           }
           return result;
       }
       public HashMap getFiltrNumbers(Vector temp){
           HashMap result= new HashMap();
             if (ConType.equals("HTTP")){
               Vector t=(Vector)Send.Data(temp,"GetFiltrNumbers",Host, Port);
               result.put("Begin", t.get(0).toString());
               result.put("End", t.get(1).toString());
              }
           
           return result;
       }
      public String getTypeName(String TypeCod){
           GetData t1 = new GetData("НомРКНомера",MSHost);
            String result=t1.getElement(TypeCod,"Код","НомерРК");
            return result;
      }
      public String getKorpusName(String KorpusCod){
           GetData t1 = new GetData("НомКорпусы",MSHost);
            String result=t1.getElement(KorpusCod,"Код","Корпус");
            return result;
      }
       public String geDopName(String DopCod){
           GetData t1 = new GetData("НомРТДополнения",MSHost);
            String result=t1.getElement(DopCod,"Код","Дополнение");
            return result;
      }
    /**
     * Возвращает скрипт маркировки
     * @param data
     * @return 
     */   
    public ArrayList GetFileText(HashMap data){
        ArrayList result= new ArrayList();
        if (ConType.equals("HTTP")){
            result=(ArrayList) Send.Data(data,"createFile", Host, Port);
        } 
        return result;
     }
   /* 
   public Vector GetFileText(Vector opt){
       Vector result= new Vector();
       if (ConType.equals("HTTP")){
            result=(Vector) Send.Data(opt,"createFile", Host, Port);
        }
       else if(ConType.equals("MySQL")){

           String LaserType = opt.get(0).toString();
           Vector options = (Vector) opt.get(2);
           if (LaserType.equals("1")){
               result = createFile(options);
           }
           else if(LaserType.equals("2")){
               
           }
           else {
             result = createFile_1(options);  
           }
           
       }
       
       
       return result;
   }
   */
 public  String getPriemka(String OrderKode){
     String result;
     GetData t = new GetData("Заказы",MSHost);
     result=t.getElement(OrderKode,"код Заказа", "Приемка"); 
  return result;
 }

   private Vector createFile(Vector opt){
        Vector text = new Vector();
        Nomenklatura.RQ.Data fft1= new Nomenklatura.RQ.Data();
        HashMap Noptions = getNomOptions(fft1.getNomeenklaturaCode(opt.get(0).toString())); 
        GetMarkerNumbers w = new GetMarkerNumbers(opt.get(0).toString(),opt.get(3).toString());
        HashMap Toptions = w.getOptions_Text(Noptions.get("РКНомер").toString(),Noptions.get("ТУ").toString());
        MSK.RQ.Data fft = new MSK.RQ.Data();
        HashMap Moptions = fft.getMskOptions(opt.get(3).toString());
        int kor;
        if (Toptions.get("KorpusID").toString()!=null){
            kor=Integer.parseInt(Toptions.get("KorpusID").toString());
        }
        else {
            kor=Integer.parseInt(Noptions.get("Корпус").toString());
        }
        HashMap Roptions = w.getOptions_Regime(kor);
        
         if (opt.get(5).toString().equals("1")){
            String scale="Scale "+Roptions.get("scaleX").toString()+","+Roptions.get("scaleY").toString();
            text.addElement(scale);
         }
        
        String power;
        if (opt.get(5).toString().equals("1")){
            power="Power "+Roptions.get("T_power").toString();
        }
        else if(opt.get(5).toString().equals("2")) {
           power="Power "+Roptions.get("T_power_2").toString(); 
        }
        else {
           power="Power "+Roptions.get("T_power_1").toString();  
        }
        String freq="Freq "+ Roptions.get("T_freq").toString();
        String speed="Speed "+ Roptions.get("T_speed").toString();
       text.addElement(power);
       text.addElement(freq);
       text.addElement(speed);
       String FontID=Roptions.get("Laser1_Font").toString();
       
       if (Noptions.get("РКНомер").toString().equals("117")){
           FontID="19";
       }
          FontString ft = new FontString(0,FontID);
        Vector GetFontString = ft.GetFontString();
        for (Iterator it = GetFontString.iterator(); it.hasNext();) {
            Object GetFontString1 = it.next();
            text.addElement(GetFontString1);
        }
       String mtext;
       String step = "vpr 0,"+Roptions.get("step").toString();
       if(!opt.get(4).toString().equals("")){
           
        if (Roptions.get("radius").toString().equals("0")){
              String mtext1="Text "+opt.get(4).toString();
              text.addElement(mtext1); 
              text.addElement(step);
       }
       else{ 
       String mtext1="circletext "+Roptions.get("radius").toString()+","+Roptions.get("circleType").toString()+","+opt.get(4).toString();  
       text.addElement(mtext1);
       }
       
       }
        if (Roptions.get("radius").toString().equals("0")){
       mtext="Text \""+opt.get(1).toString()+"\"";
       text.addElement(mtext);
       String step2;
       if (Roptions.get("circleF").toString().equals("-1")){
       step2="vpr 0,"+Roptions.get("stepX").toString();    
       }
       else {
       step2="vpr "+Roptions.get("stepX").toString()+","+Roptions.get("step").toString();
       }
       text.addElement(step2);
       }
       else{
      mtext="circletext "+Roptions.get("radius").toString()+","+Roptions.get("circleF").toString()+","+opt.get(1).toString();  
      text.addElement(mtext);
       }
       
       
       String date;
       if (Roptions.get("radius").toString().equals("0")){
       date="Date "+Toptions.get("DateFormat").toString();
       text.addElement(date);
       String step1="vpr "+Roptions.get("stepDateX").toString()+","+Roptions.get("stepDateY").toString();
       text.addElement(step1);
       }
       else{
        Locale ru = new Locale("ru");
       SimpleDateFormat dateFormat = new SimpleDateFormat("yyMM");
       
       Date datef = new Date();   
        date="circletext "+Roptions.get("radius").toString()+","+Roptions.get("circleDate").toString()+","+dateFormat.format(datef);   
        text.addElement(date);
       }
        
       String N=opt.get(2).toString();
       String counter="counter 1,"+N.substring(2) +",99999,1";
       String textcounter = null;
       
       boolean t=w.testNom();
       String pr=getPriemka(Moptions.get("код Заказа").toString());
       int pri;
       if (null!=pr){
       pri=Integer.parseInt(pr);
       }
       else {
           pri=0;
       }
       
       
       if (Roptions.get("radius").toString().equals("0")){
       textcounter="textcounter 1,4,0,1,,,"+N.substring(0,2);
       }
       else{
        textcounter="textcounter 1,4,0,1,"+Roptions.get("radius").toString()+","+Roptions.get("circleN").toString()+","+N.substring(0,2);   
       }
       text.addElement(counter);
       text.addElement(textcounter);
       
       boolean smd = false;
       int pmi;
       if (Integer.parseInt(Noptions.get("ПМИ").toString())!=0){
          pmi=Integer.parseInt(Noptions.get("ПМИ").toString());
       }
       else {
          pmi=Integer.parseInt(Moptions.get("ПМИ").toString()); 
       }
       if (pmi==2 & !Noptions.get("Участок").toString().equals("4")){
           smd=true;
       }
       if (pmi==1 || t==true||smd==true){
            switch (Roptions.get("step").toString()) {
                case "-1.5":
                    text.addElement("vpr 2.5,1.5");
                    if (pri>=3){
                        text.addElement("rotate 45");
                        text.addElement("box 1,1");
                        text.addElement("rotate 0");
                        text.addElement("scale 1,1");
                    }            break;
                case "-2.5":
                    text.addElement("vpr 3,3.5");
                    if (pri>=3){
                        text.addElement("rotate 45");
                        text.addElement("scale 1,1.5");
                        text.addElement("box 1,1");
                        text.addElement("rotate 0");
                        text.addElement("scale 1,1");
                    }            break;
                case "-2.4":
                    text.addElement("vpr 4,4.5");
                    if (pri>=3){
                        text.addElement("rotate 45");
                        text.addElement("scale 1,1.5");
                        text.addElement("box 1,1");
                        text.addElement("rotate 0");
                        text.addElement("scale 1,1");
                    }            break;
                case "-1.4":
                    text.addElement("vpr 1.8,1.5");
                    if (pri>=3){
                        text.addElement("rotate 45");
                        text.addElement("box 0.8,0.8");
                        text.addElement("rotate 0");
                        text.addElement("scale 1,1");
                    }            break;
                case "-2.1":
                    text.addElement("vpr 4.5,2.5");
                    if (pri>=3){
                        text.addElement("rotate 45");
                        text.addElement("box 1.2,1.2");
                        text.addElement("rotate 0");
                        text.addElement("scale 1,1");
                    }            break;
                default:
                    text.addElement("vpr 2.5,1.5");
                    if (pri>=3){
                        text.addElement("rotate 45");
                        text.addElement("box 1,1");
                        text.addElement("rotate 0");
                        text.addElement("scale 1,1");
                    }            break;
            }
       
            switch (Roptions.get("step").toString()) {
                case "-1.5":
                    text.addElement("vpr -5,0");
                    text.addElement("circle 0.6,0.6,64");
                    break;
                case "-2.5":
                    text.addElement("vpr -7,-0.7");
                    text.addElement("circle 1,1,64");
                    break;
                case "-2.4":
                    text.addElement("vpr -9,-1.5");
                    text.addElement("circle 1,1,64");
                    break;
                case "-1.4":
                    text.addElement("vpr -3.8,0");
                    text.addElement("circle 0.4,0.4,64");
                    break;
                case "-2.1":
                    text.addElement("vpr -9,-1");
                    text.addElement("circle 0.8,0.8,64");
                    break;
                default:
                    text.addElement("vpr -5,0");
                    text.addElement("circle 0.6,0.6,64");
                    break;
            }
        
        
       }
       
       else {
           boolean korp=false;
           if (kor==28|| kor==39){
               korp=true;
           }
       if (Noptions.get("ТУ").toString().equals("25") || Noptions.get("РКНомер").toString().equals("18")|| Noptions.get("РКНомер").toString().equals("19")){
           if (!korp){
               switch (Roptions.get("step").toString()) {
                   case "-1.5":
                       text.addElement("vpr 2.5,1.5");
                       text.addElement("vpr -5,0");
                       text.addElement("circle 0.6,0.6,16");
                       break;
                   case "-2.5":
                       text.addElement("vpr 2.5,2.5");
                       text.addElement("vpr -7,0");
                       text.addElement("circle 0.9,0.9,16");
                       break;
                   case "-2.4":
                       text.addElement("vpr 2.5,2.5");
                       text.addElement("vpr -9,-1.5");
                       text.addElement("circle 0.9,0.9,16");
                       break;
                   case "-1.4":
                       text.addElement("vpr 2,1.5");
                       text.addElement("vpr -4,0");
                       text.addElement("circle 0.6,0.6,16");
                       break;
                   case "-4":
                       text.addElement("vpr 2,1.5");
                       text.addElement("vpr -7,2.5");
                       text.addElement("circle 1,1,16");
                       break;
                   default:
                       text.addElement("vpr 2.5,1.5");
                       text.addElement("vpr -5,0");
                       text.addElement("circle 0.6,0.6,16");
                       break;
               }
           } 
       }
       }
        
        return text;
    }
    private Vector createFile_1(Vector opt){
        Vector text = new Vector();
        Nomenklatura.RQ.Data fft1= new Nomenklatura.RQ.Data();
        HashMap Noptions = getNomOptions(fft1.getNomeenklaturaCode(opt.get(0).toString())); 
        GetMarkerNumbers w = new GetMarkerNumbers(opt.get(0).toString(),opt.get(3).toString());
        HashMap Toptions = w.getOptions_Text(Noptions.get("РКНомер").toString(),Noptions.get("ТУ").toString());
        MSK.RQ.Data fft = new MSK.RQ.Data();
        HashMap Moptions = fft.getMskOptions(opt.get(3).toString());
        int kor;
        if (Toptions.get("KorpusID").toString()!=null){
            kor=Integer.parseInt(Toptions.get("KorpusID").toString());
        }
        else {
            kor=Integer.parseInt(Noptions.get("Корпус").toString());
        }
        HashMap Roptions = w.getOptions_Regime(kor);
        String power="lamp "+Roptions.get("T_Power_1").toString();
        String freq="freq "+ Roptions.get("T_Freq_1").toString();
        String speed="velocity "+ Roptions.get("T_Speed_1").toString();
       text.addElement(power);
       text.addElement(freq);
       text.addElement(speed);
         String FontID=Roptions.get("Laser2_Font").toString();
       
       if (Noptions.get("РКНомер").toString().equals("117")){
           FontID="18";
       }
       
         FontString ft = new FontString(1,FontID);
        Vector GetFontString = ft.GetFontString();
        for (Object GetFontString1 : GetFontString) {
            text.addElement(GetFontString1);
        }
        
       String mtext;
       String textN;
       String FontType=ft.GetFontType();
       if (FontType.equals("TTF")){
           textN="ttstring";
       }
       else {
           textN="text";
       }
       String step = "rmove 0,"+Roptions.get("step").toString();
       if(!opt.get(4).toString().equals("")){
           
        if (Roptions.get("circleType").toString().equals("0")){
       String mtext1=textN+" \""+opt.get(4).toString()+"\"";
       text.addElement(mtext1); 
       text.addElement(step);
       }
       else{ 
       String mtext1="ringwrite \""+opt.get(4).toString()+"\""+","+Roptions.get("circleType").toString()+","+Roptions.get("circleDate").toString()+",5";  
       text.addElement(mtext1);
       }
       
       }
       if (Roptions.get("circleType").toString().equals("0")){
       mtext=textN+"\""+opt.get(1).toString()+"\"";
       text.addElement(mtext);
       String step2="rmove "+Roptions.get("stepX").toString()+","+Roptions.get("step").toString();
       text.addElement(step2);
       }
       else{
      mtext="ringwrite \""+opt.get(1).toString()+"\""+","+Roptions.get("circleType").toString()+","+Roptions.get("circleDate").toString()+",5";  
      text.addElement(mtext);
       }
       
       
       String date=null;
       if (Roptions.get("circleType").toString().equals("0")){
       date="date \""+Toptions.get("DateFormat_1").toString()+"\"";
       text.addElement(date);
       String step1="rmove "+Roptions.get("stepDateX").toString()+","+Roptions.get("stepDateY").toString();
       text.addElement(step1);
       }
       else{
        Locale ru = new Locale("ru");
       SimpleDateFormat dateFormat = new SimpleDateFormat("yyMM");
       
       Date datef = new Date();   
        date="ringwrite \""+datef+"\","+Roptions.get("circleType").toString()+","+Roptions.get("circleN").toString()+",5";   
        text.addElement(date);
       }
       
       
       String N=opt.get(2).toString();
       String counter;  
      counter=ft.GetCounterString(N,0);
       String textcounter="counter \"Counter 1\" ";
       text.addElement(counter);
       text.addElement(textcounter);
      
       
       boolean t=w.testNom();
       String pr=getPriemka(Moptions.get("код Заказа").toString());
       int pri;
        if (null!=pr){
       pri=Integer.parseInt(pr);
       }
       else {
           pri=0;
       }
       boolean smd = false;
      int pmi;
       if (Integer.parseInt(Noptions.get("ПМИ").toString())!=0){
          pmi=Integer.parseInt(Noptions.get("ПМИ").toString());
       }
       else {
          pmi=Integer.parseInt(Moptions.get("ПМИ").toString()); 
       }
       if (pmi==2 & !Noptions.get("Участок").toString().equals("4")){
           smd=true;
       }
       if (pmi == 1 || t == true||smd == true){
            switch (Roptions.get("step").toString()) {
                case "-1.5":
                    text.addElement("rmove 2.5,2.5");
                    if (pri>=3){
                        text.addElement("rotate 45");
                        text.addElement("box 0.8");
                        text.addElement("rotate 0");
                    }           text.addElement("rmove -5,0");
                    text.addElement("circle 0.7,0.7,64");
                    break;
                case "-2.5":
                    text.addElement("rmove 3.5,2.5");
                    text.addElement("rotate 45");
                    text.addElement("box 1.2");
                    text.addElement("rotate 0");
                    text.addElement("rmove -7,0");
                    text.addElement("circle 0.9,0.9,64");
                    break;
                case "-1.4":
                    text.addElement("rmove 1.8,1.5");
                    text.addElement("rotate 45");
                    text.addElement("box 0.8");
                    text.addElement("rotate 0");
                    text.addElement("rmove -3.5,0");
                    text.addElement("circle 0.7,0.7,64");
                    break;
                case "-2.4":
                    text.addElement("rmove 4,2");
                    text.addElement("rotate 45");
                    text.addElement("box 1.2");
                    text.addElement("rotate 0");
                    text.addElement("rmove -8,0");
                    text.addElement("circle 0.9,0.9,64");
                    break;
                default:
                    text.addElement("rmove 2.5,1.5");
                    text.addElement("rotate 45");
                    text.addElement("box 0.8");
                    text.addElement("rotate 0");
                    text.addElement("rmove -7,0");
                    text.addElement("circle 0.9,0.9,64");
                    break;
            }
        
       }
       else {
             boolean korp=false;
           if (kor == 28|| kor == 39){
               korp=true;
           }
        if (Noptions.get("ТУ").toString().equals("28") || Noptions.get("РКНомер").toString().equals("18")|| Noptions.get("РКНомер").toString().equals("19")){
            if (!korp){
                switch (Roptions.get("step").toString()) {
                    case "-1.5":
                        text.addElement("rmove 2.5,2.5");
                        text.addElement("rmove -5,0");
                        text.addElement("circle 0.7,0.7,64");
                        break;
                    case "-2.5":
                        text.addElement("rmove 3.5,2.5");
                        text.addElement("rmove -6,0");
                        text.addElement("circle 1,1,64");
                        break;
                    case "-1.4":
                        text.addElement("rmove 1.8,2.5");
                        text.addElement("rmove -3.5,0");
                        text.addElement("circle 0.7,0.7,64");
                        break;
                    default:
                        text.addElement("rmove 2.5,2.5");
                        text.addElement("rmove -6,0");
                        text.addElement("circle 1,1,64");
                        break;
                }
            }
       }
       }
        
        
        return text;
     } 
   public Vector getMsk(String Spc){
       Vector result = new Vector();
       if (ConType.equals("HTTP")){
           Vector tt = new Vector();
           tt.addElement(Spc);
          result=(Vector) Send.Data(tt,"GetMskRQ", Host, Port); 
       }
       else if(ConType.equals("MySQL")){
       GetData t1 = new GetData("Номенклатура",MSHost); 
       String spc_code=t1.getElement(Spc,"наименование" , "номенклатура");
       GetData t = new GetData("МСК",MSHost);
            Vector Fields = new Vector();
            Fields.addElement("мск");
            Fields.addElement("мскРеал");
            HashMap usl = new HashMap();
            usl.put("Sort", "мскРеал");
            usl.put("КодНоменклатуры", spc_code);
            result=Utility.getSingleVector(t.getArray(usl, Fields),"мскРеал");
       
       }
       return result;
   } 
   public int getMskCount(String Msk){
       int result=0;
       if (ConType.equals("HTTP")){
          result=(Integer) Send.Data(Msk,"GetMarkerNCount", Host, Port); 
       }
      else if(ConType.equals("MySQL")){
          GetData t1 = new GetData("Мск",MSHost); 
       String msk_code=t1.getElement(Msk,"МскРеал" , "Мск");
       GetData t = new GetData("Операции",MSHost);
           Vector Fields = new Vector();
         Fields.addElement("мск");
         Fields.addElement("годных");
         Fields.addElement("Счетчик");
         Fields.addElement("проведена");
         HashMap usl = new HashMap();
         usl.put("Sort", "Счетчик");
         usl.put("мск", msk_code);
         Vector opr=t.getArray(usl, Fields);
         int count=0;
        for (Iterator it=opr.iterator();it.hasNext();) {
            Object temp_c=it.next();
            HashMap temp_c1=(HashMap)temp_c;
            
            int f=Integer.valueOf(temp_c1.get("Счетчик").toString());
            int ff=Integer.valueOf(temp_c1.get("проведена").toString());
            if (f>count & ff>0){
                count =f;
                result=Integer.valueOf(temp_c1.get("годных").toString());
            }
        }
       }
       return result;
   }
 
   public HashMap getSpcParameters(String spc, String msk){
       HashMap result = new HashMap();     
            Vector Fields= new Vector();
            Fields.addElement("Гармоника");
            Fields.addElement("наименование");
            Fields.addElement("Участок");
            Fields.addElement("ПМИ");
            Fields.addElement("ТипРК");
            Fields.addElement("ТУ");
            Fields.addElement("РКНомер");
            Fields.addElement("Корпус");
            HashMap usl = new HashMap();
            usl.put("Sort", "наименование");
            usl.put("наименование", spc);
            GetData t= new GetData("Номенклатура",MSHost);
            Vector opt=t.getArray(usl, Fields);
            result=(HashMap)opt.get(0);
            
            GetData t1= new GetData("МСК",MSHost);
            String polaris=t1.getElement(msk, "мскРеал", "Поларис");
            result.put("Поларис", polaris);
            
            int pmi_int=Integer.valueOf(result.get("ПМИ").toString());
            if (pmi_int==0){
              String pmi=t1.getElement(msk, "мскРеал", "ПМИ");
              result.put("ПМИ", pmi);
            }
            
            
     return result;
   } 
  
  public HashMap getPath(String Mtype){
      HashMap result = new HashMap();
      if (ConType.equals("HTTP")){
      result=(HashMap) Send.Data(Mtype,"getOptions",Host, Port);
      }
      return result;
  } 
 public Vector getMarkerLogo(Vector data){
      Vector result = new Vector();
      if (ConType.equals("HTTP")){
       result=(Vector) Send.Data(data,"Get_Marker_Logo", Host, Port);
      }
      return result;
  }  
 public String getServerDate(){
     String result = "";
     if (ConType.equals("HTTP")){
      result=(String) Send.Data("","getServerDate", Host, Port);   
     }
     return result;
 }
  public Vector getTableData(String type, String Spc){
     Vector result= new Vector();
     String serv = null;
        if (type.equals("Resonator")){
            serv="GetMarkerTable";
        }
        else if(type.equals("Filtr")){
            serv="GetFiltrTable";
        }
        else if(type.equals("Interval")){
            serv="Get_interval_table";
        }
      if (ConType.equals("HTTP")){
          result=(Vector) Send.Data(Spc,serv, Host, Port);
     } 
      return result;
  }
}
