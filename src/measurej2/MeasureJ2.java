/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2;


import ConfigUtils.ReadConfig;
import ConfigUtils.WriteConfig;
import Opr.Delivery.WareHouseDeliveryForm;
import Opr.Select.Form.SelectFrame;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import measurej2.Conection.ConnectToServers;
import measurej2.Config.Config_Template;
import measurej2.Login.AuthForm;
import measurej2.Login.KeySearch;
import measurej2.Login.Start_Frame;
import updateutils.Update;


/**
 *
 * @author dima
 */
public class MeasureJ2 {
  private static HashMap Config;
  private static HashMap MarkerConfig;
  private static Start_Frame load;
  private static String ID;
  private static WareHouseDeliveryForm Ware;
  private static SelectFrame Sel_Frame;
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        load= new Start_Frame();
       load.setTitle("База данных ПКР и Ф");
       Image image;
        try {
            image = ImageIO.read(MeasureJ2.class.getResourceAsStream("Images/morion32.png"));
             load.setIconImage(image);
        } catch (IOException ex) {
            Logger.getLogger(MeasureJ2.class.getName()).log(Level.SEVERE, null, ex);
        }
       load.setLocationRelativeTo(null);
       load.setVisible(true);
       load.setStatus("Загрузка конфигурации", 0);
     /* try {
          Thread.sleep(300);
      } catch (InterruptedException ex) {
          Logger.getLogger(MeasureJ2.class.getName()).log(Level.SEVERE, null, ex);
      }
*/
      String MarkerConfinName=WriteConfig.GetFullPath("Marker", "");
      File f1= new File(MarkerConfinName);
      if (!f1.exists()){
         Config_Template.CreateMarkerConfig();
      }
      try {
          MarkerConfig=ReadConfig.Read("Marker", "");
          measurej2.Options.Options.setMarkerType(MarkerConfig.get("MarkerType").toString());
      } catch (IOException ex) {
          Logger.getLogger(MeasureJ2.class.getName()).log(Level.SEVERE, null, ex);
      }
      
      String FullName=WriteConfig.GetFullPath("Measure", "");
      File f= new File(FullName);
      if (!f.exists()){
            Config_Template.CreateConfig();
      }
      try {
          Config=ReadConfig.Read("Measure", "");
      } catch (IOException ex) {
         
      }
      if (Config!=null){
          if (!Config.isEmpty()){
             load.setStatus("Конфигурация загружена...", 1);
            /* try {
                  Thread.sleep(300);
              } catch (InterruptedException ex) {
                  Logger.getLogger(MeasureJ2.class.getName()).log(Level.SEVERE, null, ex);
              }
*/
             load.setStatus("Поиск серверов...", 2);
             if(!ConnectToServers.TestServers(Config)){
               load.setStatus("Соединение установлено... Сервер "+measurej2.Options.Options.getConnectionType()+"  IP "+measurej2.Options.Options.getActiveServer().get("IP").toString()+":"+measurej2.Options.Options.getActiveServer().get("Port").toString(), 3);
               /*  try {
                     Thread.sleep(500);
                 } catch (InterruptedException ex) {
                     Logger.getLogger(MeasureJ2.class.getName()).log(Level.SEVERE, null, ex);
                 }
*/
               load.setStatus("Проверка обновлений программы",6);
                
               HashMap local= new HashMap();
               local.put("ProgramType", measurej2.Options.Options.getProgramName());
               local.put("Version", measurej2.Options.Options.getVersion());
               String FileName=DiskUtils.FilesUtils.CurrentDir()+measurej2.Options.Options.getProgramName()+".jar";
               
             
                 try {
                     local.put("MD5", DiskUtils.FilesUtils.GetMD5String(FileName).get("MD5"));
                 } catch (IOException ex) {
                     Logger.getLogger(MeasureJ2.class.getName()).log(Level.SEVERE, null, ex);
                 } catch (NoSuchAlgorithmException ex) {
                     Logger.getLogger(MeasureJ2.class.getName()).log(Level.SEVERE, null, ex);
                 }
               
               Update up= new Update(measurej2.Options.Options.getConnectionType(),measurej2.Options.Options.getActiveServer().get("IP").toString(),measurej2.Options.Options.getActiveServer().get("Port").toString(),local);
               boolean needUpdate=up.isNeedUpdate();
               
          /*     
                try {
                     Thread.sleep(1000);
                 } catch (InterruptedException ex) {
                     Logger.getLogger(MeasureJ2.class.getName()).log(Level.SEVERE, null, ex);
                 }
               */ 
                 try {
                     /*
                     Thread.sleep(1000);
                   */
                     load.setStatus("Авторизация...", 4);
                     
                     load.setStatus("Поиск электронного ключа...", 4);
                     measurej2.Options.Options.setUser(KeySearch.getUserEkey());
                     if ((Boolean)measurej2.Options.Options.getUser().get("authorization")){
                     load.setStatus("Пользователь "+measurej2.Options.Options.getUser().get("Fname").toString()+" "+measurej2.Options.Options.getUser().get("NName").toString(), 5);
                     Thread.sleep(1000);
                     }
                     else {
                       load.setStatus("Ключ не найден...", 4);  
                       //Thread.sleep(500);
                       load.setStatus("Загрузка формы авторизации...", 4);  
                       AuthForm auth = new AuthForm();
                       auth.setTitle("Авторизация");
                        try {
                             image = ImageIO.read(MeasureJ2.class.getResourceAsStream("Images/morion32.png"));
                              load.setIconImage(image);
                            } catch (IOException ex) {
                                     Logger.getLogger(MeasureJ2.class.getName()).log(Level.SEVERE, null, ex);
                            }
                        auth.setLocationRelativeTo(null);
                        auth.setVisible(true);
                     }
                     
                 } catch (InterruptedException ex) {
                     Logger.getLogger(MeasureJ2.class.getName()).log(Level.SEVERE, null, ex);
                 }
               
               
               
               
             }
              
             
          }
          else {
             load.setStatus("Ошибка загрузки файла конфигурации...", 1);  
          }
      }
       
    }
    public static HashMap getConfig(){
        return Config;
    }
    public static void authorization(){
        if ((Boolean)measurej2.Options.Options.getUser().get("authorization")){
           load.setStatus("Пользователь "+measurej2.Options.Options.getUser().get("Fname").toString()+" "+measurej2.Options.Options.getUser().get("NName").toString(), 5); 
            try {
                Thread.sleep(1000);
                Sel_Frame= new SelectFrame();
                 Sel_Frame.setTitle("Выбор операции");
       Image image;
        try {
            image = ImageIO.read(MeasureJ2.class.getResourceAsStream("Images/morion32.png"));
             Sel_Frame.setIconImage(image);
        } catch (IOException ex) {
            Logger.getLogger(MeasureJ2.class.getName()).log(Level.SEVERE, null, ex);
        }
       Sel_Frame.setLocationRelativeTo(null);
       Sel_Frame.setVisible(true);
       load.setVisible(false);
                
            } catch (InterruptedException ex) {
                Logger.getLogger(MeasureJ2.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
}
