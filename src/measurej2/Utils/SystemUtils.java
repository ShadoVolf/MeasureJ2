/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package measurej2.Utils;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/**
 *
 * @author dima
 */
public class SystemUtils {
 
    /**
     * Проверяет наличие директории по указанному пути. Если ее нет создает
     * @param Path
     * @return Возвращает лог операции
     */
    public static String CheckAndCreateDirectory(String Path){
        String result;
        Path path = Paths.get(Path);
     if (!Files.exists(path)) {
            try {
                Files.createDirectories(path);
                System.out.println("Директория " + Path + " создана.");
                result = "Директория " + Path + " создана.";
            } catch (IOException e) {
                System.err.println("Ошибка при создании директории: " + e.getMessage());
                result = "Ошибка при создании директории: " + e.getMessage();
            }
        } else {
            System.out.println("Директория " + Path + " уже существует.");
            result = "Директория " + Path + " уже существует.";
        }   
     return result;   
    }
   /**
    * Сохраняет поток в файл по пути Path
    * @param stream - Входящий поток
    * @param Path - Путь для сохранения файла
    * @return  - Лог сообщение
    */ 
    public static String SaveStreamToFile(InputStream stream,String Path){
        String result;
        try (FileOutputStream outputStream = new FileOutputStream(Path)) {
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = stream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
           result = "Поток сохранен в файл: " + Path; 
        } catch (IOException e) {
            System.err.println("Ошибка при сохранении потока в файл: " + e.getMessage());
            result = "Ошибка при сохранении потока в файл: " + e.getMessage();
        }
        
        return result;
    }
 /**
  * Сохранение строки в файл
  * @param stream
  * @param Path
  * @return 
  */
    public static String SaveStringToFile(String stream,String Path){
        String result;
       try (FileWriter writer = new FileWriter(Path)) {
            writer.write(stream);
            result = "Строка сохранена в файл: " + Path; 
        } catch (IOException e) {
            System.err.println("Ошибка при записи в файл: " + e.getMessage());
            result = "Ошибка при сохранении строки в файл: " + e.getMessage();
        }
        
        return result;
    }
  /**
   * Записывает данные из HashMap который содержит несколько ArrayList по строчно в файл размер массиво должне быть одинавковый
   * @param data - Данные
   * @param Path - путь к файлу полный
   * @return Строчку лога
   */  
    public static String SaveHashMapListToFile(LinkedHashMap data, String Path){
      String result;
      String Header_STR = "";
      Object[] temp_ar =  new Object[data.size()];
      ArrayList fin = new ArrayList();
      int count = 0;
      int count_P=0;
        for (Iterator it = data.keySet().iterator(); it.hasNext();) {
            String key = (String) it.next();
            ArrayList temp = (ArrayList)data.get(key);
            count = temp.size();
            Header_STR = Header_STR + key +" ";
            temp_ar[count_P] = temp;
            count_P++;
            
        }
       fin.add(Header_STR); 
        for (int i=0;i<count;i++){
            String str ="";
            for (Object ls:temp_ar){
                ArrayList temp_1 = (ArrayList)ls;
                str = str + temp_1.get(i).toString()+" ";
            }
          fin.add(str);
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(Path))) {
            for (Object line : fin) {
                writer.write(line.toString());
                writer.newLine();
            }
            System.out.println("Данные успешно записаны в файл.");
            result = "Данные успешно записаны в файл.";
        } catch (IOException e) {
            System.err.println("Ошибка при записи данных в файл: " + e.getMessage());
            result = "Ошибка при записи данных в файл: " + e.getMessage();
        }
      
      
       return result; 
    }
  /**
  * Возвращает значение локального IP адреса компьютера
  * @return 
  */
  public static String getIPLocal(){
 InetAddress in = null;
        try {

            Enumeration e = NetworkInterface.getNetworkInterfaces();
            while(e.hasMoreElements())
            {
                NetworkInterface n = (NetworkInterface) e.nextElement();
                Enumeration ee = n.getInetAddresses();
                while (ee.hasMoreElements())
                {
                    InetAddress i = (InetAddress) ee.nextElement();
                    String tr = i.getHostAddress();
                    if (tr.contains("172")){
                        in=i;
                    }
                }
            }
            
        } catch (SocketException ex) {
    
            
        }
        return in.getHostAddress();
    } 
  
    public static void printTableUpdateFilesList(ArrayList table){

         System.out.println("Updated files table"); 

       
      TableList tl = new TableList(8, "Name", "Size","Size Local","Version","MD5","MD5 Local","Folder", "Updated").sortBy(0).withUnicode(false);
       
        for (Iterator it = table.iterator(); it.hasNext();)
        {
            HashMap key = (HashMap)it.next();
            String Folder;
            if (key.get("Folder")!=null){
                Folder = key.get("Folder").toString();
            }
            else {
                Folder="";
            }
            tl.addRow(key.get("Name").toString(), key.get("Size").toString(),key.get("Size_Local").toString(),key.get("Version").toString(),key.get("MD5").toString(),key.get("MD5_Local").toString(),Folder, key.get("Update").toString());
        }
//**********************************************************************************************
         tl.print();

      
  }
}
