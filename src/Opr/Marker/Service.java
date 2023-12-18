/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Marker;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.util.Vector;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author dima
 */

public class Service {
 private final int Machine_Type;   
 private final String LaserTempPath; 
 private final String LaserExePath; 
 private boolean needLogo;
 public Service(int Mtype){
   Machine_Type=Mtype; 
   needLogo=false;
   getMarkerData dt = new getMarkerData();
   HashMap options = dt.getPath(String.valueOf(Machine_Type));
   LaserExePath=options.get("Exe").toString();
   if (Mtype==1 || Mtype==2){
    LaserTempPath=options.get("temp").toString();
   }
   else {
       String temp=options.get("temp").toString().substring(1);
      LaserTempPath= temp.replace("//", "\\\\");
   }
 }  
 public String getPath(){
     return LaserTempPath;
 }
private String getFileName(String Code){
    String name = null;
    if (Machine_Type==3){
             name=LaserTempPath+Code+".mrk"; 
             }
             else {
              name=LaserTempPath+Code+".lsc"; 
             }
    return name;
} 
 public boolean getNeedLogo(){
       return needLogo;
   }
 public boolean writeToMarkerFile(Vector data,String Code,int laser){
       boolean result = false;
        PrintWriter zzz;
        killMarker();
       File file = new File(getFileName(Code));
        if (file.exists()){
            file.delete();
        }

       try
         {   
             
             if (laser==3){
              File file1 = new File(LaserTempPath+"temp1.mrk");
                if (file1.exists()){
                    file1.delete();
                 }   
               zzz = new PrintWriter(LaserTempPath+"temp1.mrk","utf-8");  
             }
             else {
                   File file1 = new File(LaserTempPath+"temp1.lsc");
                if (file1.exists()){
                    file1.delete();
                 }   
               zzz = new PrintWriter(LaserTempPath+"temp1.lsc","utf-8");
             }
            
           for (Iterator it = data.iterator(); it.hasNext();) {
               Object text11 = it.next();
               String temp = "";
                   temp=text11.toString();
               zzz.println(temp);
               if (text11.toString().contains("include")||text11.toString().contains("loadpcxdotss")){
                   needLogo=true;
               }
           }
         zzz.flush();
         zzz.close();
         if (laser==3){
             ChangeCodePage(LaserTempPath+"temp1.mrk",getFileName(Code));
         }
         else {
            ChangeCodePage(LaserTempPath+"temp1.lsc",getFileName(Code)); 
         }
             result=true;
             
         }
         catch(FileNotFoundException e)
         {
             result=false;
         } catch (UnsupportedEncodingException ex) {
         Logger.getLogger(Service.class.getName()).log(Level.SEVERE, null, ex);
     } catch (IOException ex) {
         Logger.getLogger(Service.class.getName()).log(Level.SEVERE, null, ex);
     }
           
       
       return result;

   } 
 private static void ChangeCodePage(String tempFile, String resultFile) throws IOException
    {
        int BUFFER_SIZE = 1000;
        try (final FileInputStream    fileInputStream    = new FileInputStream(tempFile);
             final InputStreamReader  inputStreamReader  = new InputStreamReader(fileInputStream, "utf-8");
             final FileOutputStream   fileOutputStream   = new FileOutputStream(resultFile);
             final OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, "windows-1251"))
        {
            final char[] buffer = new char[BUFFER_SIZE];
            int readed;
            while ((readed = inputStreamReader.read(buffer, 0, BUFFER_SIZE)) > 0)
                outputStreamWriter.write(buffer, 0, readed);
        }
    }
 public boolean writeLogo(Vector logo,String Code,int Laser){
       boolean result =false;
       String Exp;
       if (Laser==3){
           Exp=".pcx";
           
       }
       else {
           Exp=".vec";
       }
        byte[] logobyte;
        logobyte=(byte[])logo.get(0);
        File file = new File(LaserTempPath+Code+Exp);
        if (file.exists()){
                 if (file.delete()){
                   FileOutputStream fos=null;
                     try {
                         fos = new FileOutputStream(LaserTempPath+Code+Exp);
                         fos.write(logobyte, 0, logobyte.length);
                         fos.flush();
                         //fos.close();
                         //fos=null;
                         result=true;
                     } catch (FileNotFoundException ex) {
                         result=false;
                         Logger.getLogger(Service.class.getName()).log(Level.SEVERE, null, ex);
                     } catch (IOException ex) {
                         Logger.getLogger(Service.class.getName()).log(Level.SEVERE, null, ex);
                         result=false;
                     } finally {
                         try {
                             if (fos!=null){
                                fos.close();
                                fos=null;
                             }
                         } catch (IOException ex) {
                             Logger.getLogger(Service.class.getName()).log(Level.SEVERE, null, ex);
                             result=false;
                         }
                     }
                 }
                 else {
                   FileOutputStream fos=null;
                     try {
                         fos = new FileOutputStream(LaserTempPath+Code+"_1"+Exp);
                         fos.write(logobyte, 0, logobyte.length); 
                         fos.flush();  
                         fos.close();
                         fos=null;
                         result=true;
                     } catch (FileNotFoundException ex) {
                         Logger.getLogger(Service.class.getName()).log(Level.SEVERE, null, ex);
                         result=false;
                     } catch (IOException ex) {
                         Logger.getLogger(Service.class.getName()).log(Level.SEVERE, null, ex);
                         result=false;
                     } finally {
                         try {
                             fos.close();
                         } catch (IOException ex) {
                             Logger.getLogger(Service.class.getName()).log(Level.SEVERE, null, ex);
                             result=false;
                         }
                     }
                 }
            }
            else {
           try {
               FileOutputStream fos=new FileOutputStream(LaserTempPath+Code+Exp);
               fos.write(logobyte, 0, logobyte.length);
               fos.flush();
               fos.close();
               fos=null;
               result=true;
           } catch (IOException ex) {
               Logger.getLogger(Service.class.getName()).log(Level.SEVERE, null, ex);
               result=false;
           }

            }
        
       
       return result;
   } 
 
 public boolean runMarker(String Code){
       boolean result;
         Runtime r =Runtime.getRuntime();
         Process p =null;
            String cmd[]={LaserExePath,getFileName(Code)};
                  try{
                    p=r.exec(cmd);
                    result=true;
                    }
                catch(IOException e)
                           {result=false;} 
       return result;
   }
 
 
 
  public void killMarker(){
        try {
    String line;
    Process p = Runtime.getRuntime().exec(System.getenv("windir") +"\\system32\\"+"tasklist.exe");
    BufferedReader input = new BufferedReader(new InputStreamReader(p.getInputStream()));
    String m;
    if (Machine_Type==0){
        m="Marker.exe";
    }
    else{
        m="marker";
    }
    while ((line = input.readLine()) != null) {
        if (line.contains(m)){
            if (Machine_Type==0){
             Runtime.getRuntime().exec(System.getenv("windir") +"\\system32\\"+"taskkill.exe /F /IM Marker.exe");  
            }
            else {
               Runtime.getRuntime().exec(System.getenv("windir") +"\\system32\\"+"taskkill.exe /F /IM marker.exe");    
            }
        }
    }
    input.close();
} catch (IOException err) {
}
    }
}
