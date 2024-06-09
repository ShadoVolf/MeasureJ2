/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Utils;

import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.regex.Pattern;
import measurej2.Utils.DB.GetServerDateTime;
import measurej2.Utils.Forms.warningMesFrame;

/**
 *
 * @author dima
 */
public class Utility {
    
     /**
     * Преобразовывает ArrayList из HashMap в HashMap с указанным полем в качестве ключа
     * @param list - Список
     * @param key - Имя поля
     * @return 
     */
    public static HashMap ArrayList_To_HashMap(ArrayList<HashMap> list, String key){
        HashMap result= new HashMap();
        for (HashMap rec:list){
            result.put(rec.get(key).toString(),rec);   
        }
        
        return result;
    }
    /**
     * Преобразует данные полученные ид БД в ыормате List<HashMap> в формат HashMap
     * @param list - массив данных
     * @param key - название строки ключа
     * @param value -  название строки значения
     * @return 
     */
    public static HashMap Table_To_HashMap(ArrayList<HashMap> list, String key, String value){
        HashMap result = new HashMap();
        for (HashMap rec:list){
            result.put(rec.get(key).toString(), rec.get(value));
        }
        
        
        return result;
    }
   
    public static String HashMapKeyToString(HashMap data){
        String result = "";
        Iterator it=data.entrySet().iterator();
        while (it.hasNext()){
            Map.Entry entry= (Map.Entry)it.next();
            String key=entry.getKey().toString();
            if (result.equals("")){
                result=key;
            }
            else {
                result=result+" "+key;
            }  
        }
        
        return result;
    }
    public static String ArrayToString(ArrayList data, String rev){
        String result="";
        Iterator it =data.iterator();
        while (it.hasNext()){
            if (result.equals("")){
                result=it.next().toString();
            }
            else {
                result=result+rev+it.next().toString();
            }
        }
        
        return result;
    }
    public static HashMap Vector_To_HashMap(Vector data, String Key){
        HashMap result= new HashMap();
        for (int i=0;i<data.size();i++){
            HashMap temp= (HashMap)data.get(i);
            String Temp_Name=temp.get(Key).toString();
            result.put(Temp_Name, temp);
        }
        
        return result;
    }
   public static ArrayList Vector_To_ArrayList(Vector data, String Field){
        ArrayList result= new ArrayList();
        for (int i=0;i<data.size();i++){
            HashMap temp= (HashMap)data.get(i);
            String Temp_Name=temp.get(Field).toString();
            result.add(Temp_Name);
        }
        
        return result;
    } 
   /**
    * Преобразует данные из формата DataFraim ArrrayList из HashMap в Список ArrayList заданных полей
    * @param data данные таблица
    * @param Field - поле выборки
    * @return 
    */
    public static ArrayList Table_To_ArrayList(ArrayList data, String Field){
        ArrayList result= new ArrayList();
        for (var tempdata:data){
            HashMap temp= (HashMap)tempdata;
            String Temp_Name=temp.get(Field).toString();
            result.add(Temp_Name);
        }
        
        return result;
    } 

    /**
     *
     * @return Возвращает текущую дату в формате dd.MM.yy hh:mm:ss
     * Сначала запрашивается дата с сервера затем если дата нулевая берется дата с локальной машины
     */
    public static String getDateStamp(){
     String result=getServerDateStamp();
        if (result!=null){
           return result; 
        }
        else {
            return getLocalDateStamp();
        }
    }

    /**
     *
     * @return Возвращает серверную текущую дату в формате dd.MM.yy hh:mm:ss
     */
    public static String getServerDateStamp(){
        GetServerDateTime t= new GetServerDateTime();
        return t.getDateTime();
    }

    /**
     *
     * @return Возвращает  локальную текущую дату в формате dd.MM.yy hh:mm:ss
     */
    public static String getLocalDateStamp(){
     Date date = new Date();
    SimpleDateFormat formatForDateNow = new SimpleDateFormat("dd.MM.yy hh:mm:ss");
    String result=formatForDateNow.format(date);
    return result;   
    }
   /**
    * Возвращает строчку локального времени для имен файлов
    * @return 
    */ 
    public static String getLocalDateStampForFile(){
     Date date = new Date();
    SimpleDateFormat formatForDateNow = new SimpleDateFormat("dd_MM_yy hh_mm_ss");
    String result=formatForDateNow.format(date);
    return result;   
    }
    public static Vector Hashmap_To_Vector(HashMap data){
        Vector result= new Vector();
        for (Iterator it = data.keySet().iterator(); it.hasNext();){
            Object key = it.next();
            result.addElement(data.get(key));
        }
        
        return result;
    }
      public static Vector getSingleVector(Vector temp,String ID){
        Vector result= new Vector();
        for (Iterator it = temp.iterator(); it.hasNext();) {
            Object temp2 = it.next();
            HashMap temp1=(HashMap)temp2;
            result.addElement(temp1.get(ID).toString());
               }
        return result;
    }
      public static String CreateSerNum(String Ser,int N){
          String result="";
          if (N<10){
                   result=Ser+"000"+String.valueOf(N);  
                 }
                 if (N>=10 & N<100){
                     result=Ser+"00"+String.valueOf(N); 
                 }
                 if (N>=100 & N<1000){
                     result=Ser+"0"+String.valueOf(N); 
                 }
                 if (N>=1000){
                 result=Ser+String.valueOf(N);
                 }
          
          return result;
      }
      public static void WarningMessage(String text){
             warningMesFrame mes = new warningMesFrame();
             String[] text1 = new String[1];
             text1[0]=text;
             mes.setText(text1);
             mes.setLocationRelativeTo(null);
             mes.setVisible(true); 
      }
      /**
       * Разделяет строку на набор строк с разделителем пробел
       * @param Data
       * @return 
       */
      public static ArrayList getListFromString(String Data){
          return getListFromString(Data," ");
      }
     /**
      * Разделяет строку на набор строк
      * @param Data строка
      * @param Pat ArrayList
      * @return 
      */ 
      public static ArrayList getListFromString(String Data, String Pat){
          ArrayList result;
          Pattern pattern;
          pattern=Pattern.compile(Pat);
          String[] temp = pattern.split(Data);
          result=new ArrayList(Arrays.asList(temp));
          return result;
      }
     /**
      * разделяет ArrayList на два содрежащие четные и нечетные индексы основного
      * @param data - основной массив
      * @param list_names - имена новых листов
      * @return  - возвращает HashMap с ArrayList
      */ 
      public static LinkedHashMap divArrayList(ArrayList data, String[] list_names){
          LinkedHashMap result =  new LinkedHashMap();
          List evenIndexList = new ArrayList<>();
        // Создание ArrayList для четных индексов
        for (int i = 0; i < data.size(); i += 2) {
            evenIndexList.add(data.get(i));
        }
        // Создание ArrayList для нечетных индексов
        List oddIndexList = new ArrayList<>();
        for (int i = 1; i < data.size(); i += 2) {
            oddIndexList.add(data.get(i));
        }
          result.put(list_names[0], evenIndexList);
          result.put(list_names[1], oddIndexList);
          return result;
      }
    /**
     * Преобразует Double в строку убирая оконечные нули
     * @param t - Число
     * @return  Выходная строка
     */
    public static String changetype (Double t){
       String temp = null;
       boolean yy=false;
       String text=String.valueOf(t);
       boolean k=false;
       int count = 0;
       for (int i=0; i<text.length();i++){
           String h=text.substring(i, i+1);
           
           if(h.equals(".") ||h.equals(",") ){
               k=true;
               count=i;
           }
       }
       if(!k){
           temp=text;
       }
       else{
          
           int count1=0;
           
           for (int j=text.length();j>count;j--){
             if (!text.substring(j-1, j).equals(".") & !text.substring(j-1, j).equals(",") ){  
               if(Integer.parseInt(text.substring(j-1, j))==0){
                 count1++;  
               }
               else {
                   break;
               }
             }
               else{
                 yy=true;
                   break;
               }
           }
           if(yy){
           temp=text.substring(0,text.length()-count1-1);
           }
           else{
            temp=text.substring(0,text.length()-count1);   
           }
       }
       
       return temp;
   }
      public static boolean isDigit(String s) throws NumberFormatException {
    try {
        Integer.parseInt(s);
        return true;
    } catch (NumberFormatException e) {
        return false;
    }
}
      
    /**
     * Выводит содержимое компонента на печать
     * @param component - имя компонента
     */
    public static void printComponenet(Component component){
  PrinterJob pj = PrinterJob.getPrinterJob();
  pj.setJobName(" Print Component ");

  pj.setPrintable (new Printable() {    
    public int print(Graphics pg, PageFormat pf, int pageNum){
      if (pageNum > 0){
      return Printable.NO_SUCH_PAGE;
      }

      Graphics2D g2 = (Graphics2D) pg;
      g2.translate(pf.getImageableX(), pf.getImageableY());
      component.paint(g2);
      return Printable.PAGE_EXISTS;
    }
  });
  if (pj.printDialog() == false)
  return;

  try {
        pj.print();
  } catch (PrinterException ex) {
        // handle exception
  }
}     
}
