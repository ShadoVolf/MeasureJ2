/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Equipment.NetworkAnalyzer.VNA;

import Opr.Measure.Parameters.Spc_Scan_Options;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import measurej2.Utils.SystemUtils;
import static measurej2.Utils.SystemUtils.CheckAndCreateDirectory;
import static measurej2.Utils.SystemUtils.SaveHashMapListToFile;
import measurej2.Utils.Utility;

/**
 *
 * @author dima
 */
public class VNA_Socket {
    private final String IP ="127.0.0.1";
    private final int port = 5025;
    private  Socket client;
    
  public  VNA_Socket(){
        try {
            client = new Socket (IP, port) ;
        } catch (IOException ex) {
            Logger.getLogger(VNA_Socket.class.getName()).log(Level.SEVERE, null, ex);
        }
  } 
    
  /**
   * Возвращает идентификатор прибора
   * @return 
   */  
   public String getType(){
       String result = null;
        OutputStream outstream = null;
        try {
            if (client == null){            //В случае первого запуска
               client = new Socket (IP, port) ; //открываем порт
            }
            if (client.isClosed()){   // Если соединение закрыто открваем его
                client = new Socket (IP, port) ;
            }
            outstream = client .getOutputStream();
            PrintWriter out = new PrintWriter(outstream);
            out.print("*IDN?\n");
            out.flush();
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(client.getInputStream()));
            result=in.readLine();
            
            
        } catch (IOException ex) {
            Logger.getLogger(VNA_Socket.class.getName()).log(Level.SEVERE, null, ex);
        }
        finally {
            try {
                outstream.close();
            } catch (IOException ex) {
                Logger.getLogger(VNA_Socket.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return result;
   }
  /**
   * Устанавливает настройки измерения
   * @param data 
   */ 
   public void setOptions(Spc_Scan_Options data){
      OutputStream outstream = null;
        try {
            if (client.isClosed()){
                client = new Socket (IP, port) ;
            }
            outstream = client .getOutputStream();
            PrintWriter out = new PrintWriter(outstream);
            String start = "SENS:FREQ:STAR "+data.getValue("Start")+ "\n"; //Запись Начальной частоты сканирование
            out.print(start);
            out.print("SENS:FREQ:STOP "+data.getValue("End")+ "\n"); //Запись частоты окнчания сканирования
            out.print("SENS:SWE:POIN "+data.getValue("Point")+ "\n"); //Количество точек измерения
            out.print("SENS:BAND "+data.getValue("Filtr")+ "\n"); //Фильтр ПЧ
            out.print("SENS:SWE:POIN:TIME "+data.getValue("Delay")+ "\n"); // Задержка перед измеренимя
            out.print("SENS:SWE:TYPE LIN\n"); // Тип сканирования
            out.print("CALC:PAR:DEF S21\n"); // Выбор типа выхолных данных S21
            out.print("CALC:PAR:SEL\n"); // Выбор типа выхолных данных S21
            out.print("SOUR:POW:LEV:IMM:AMPL"+data.getValue("Power")+"\n"); // Мощность дБм
            out.print("CALC:SMO:STATE"+data.getValue("Smooth")+"\n"); // Сглаживание
            out.print("CALC:SMO:APER"+data.getValue("Appperture")+"\n"); // Аппертура сглаживание
            out.print("TRIG:SOUR BUS\n"); // Установка управддения тригенром запуска на шину.
            out.flush();
        } catch (IOException ex) {
            Logger.getLogger(VNA_Socket.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                outstream.close();
            } catch (IOException ex) {
                Logger.getLogger(VNA_Socket.class.getName()).log(Level.SEVERE, null, ex);
            }
        }  
   }
   
  
 /**
  * Выполняет калибровку
     * @param data Парметры калибровки
     * @param Path Путь к директории калибровочных файлов
     * @param File Название файла калибровки
  */ 
 public void Callibrate(Spc_Scan_Options data, String Path, String File){
       setOptions(data);
      OutputStream outstream = null;
      try {
            if (client.isClosed()){
                client = new Socket (IP, port) ;
            }
            outstream = client .getOutputStream(); // Создаем исходящий поток
            InputStream in_st = client.getInputStream();// создаем входящий поток
            BufferedReader in = new BufferedReader(   
                    new InputStreamReader(in_st));
            String line;
            PrintWriter out = new PrintWriter(outstream);
            out.print("SENS:CORR:STATE OFF\n"); // Выключаем коррекцию
            out.print("SENS:CORR:COLL:METH:RESP:THRU 2,1\n"); // Устанавливаем метод калибровки на проход перемычка
            out.print("SENS:CORR:COLL:ACQ:THRU 2,1\n"); // Запускаем калибровку
            out.flush();
            out.print("*OPC?\n"); //Запрос на окончание выполнение команды
            out.flush();
             if ((line = in.readLine()) != null) {
                    System.out.println(line);
                  }
            out.print("SENS:CORR:COLL:SAVE\n");   //Активируем калибровку
            out.flush();
            out.print("SENS:CORR:COEF? ET,2,1\n"); // Получаем результаты калибровки
            out.flush();  
            CheckAndCreateDirectory(Path);
                if ((line = in.readLine()) != null) {
                    System.out.println(line);
                    SystemUtils.SaveStringToFile(line, Path+"\\"+File+".bin"); // сохряняем поток в файл
                    String[]  names = {"REAL", "IMG"};
                    LinkedHashMap temp =  Utility.divArrayList(Utility.getListFromString(line,","), names);//Получаем данные калибровки
                    out.print("SENS:FREQ:DATA?\n"); //Запрос частот сканирования
                    out.flush();
                if ((line = in.readLine()) != null) {
                    System.out.println(line);
                    ArrayList F = Utility.getListFromString(line, ",");//Преобразуем в массив
                    temp.put("FREQ", F);
                  }
                SaveHashMapListToFile(temp,Path+"\\"+File+".txt"); // Сохраняем результаты вместе с частотой в текстовый файл
                  }
            out.print("MMEM:STOR:CHAN1:CAL "+ Path+"\\"+File+"\n"); //Сохраняем результаты в файл
            out.flush(); 
            
        } catch (IOException ex) {
            Logger.getLogger(VNA_Socket.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                outstream.close();
            } catch (IOException ex) {
                Logger.getLogger(VNA_Socket.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
     
 } 
 /**
  * Получает данные с прибора
  * @param Parameter
     * @param data Парметры измерения
  * @return 
  */ 
 public HashMap Measure(String[] Parameter,Spc_Scan_Options data){
     HashMap result = new HashMap();
     setOptions(data); //Устанавливаем параметры измерения
     OutputStream outstream = null;
      try {
            if (client.isClosed()){
                client = new Socket (IP, port) ;
            }
            outstream = client .getOutputStream();
            PrintWriter out = new PrintWriter(outstream);
            out.print("TRIG:SOUR BUS\n"); // Установка управления тригером запуска на шину.
            out.print("TRIG:SING\n"); // Триггер на единичные измерения
            out.flush();
            out.print("*OPC?\n"); //Запрос на окончание выполнение команды
            out.flush();
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(client.getInputStream()));
            String OPC_RES=in.readLine();
            //ПРоверяем выолнение если не закончено 
           if (OPC_RES.equals("1")){
             out.print("SENS:FREQ:DATA?\n"); //Запрос частот сканирования
             out.flush();
             String line;
                if ((line = in.readLine()) != null) {
                    System.out.println(line);
                    ArrayList F = Utility.getListFromString(line, ",");//Преобразуем в массив
                    result.put("FREQ", F);
                  }
               for (String par:Parameter) {
                 out.print("CALC:SEL:FORM "+par+"\n"); //Установка выходного формата данных 
                 out.flush();
                 out.print("CALC:SEL:DATA:FDAT?\n"); // Запрос данных
                 out.flush();
                  if ((line = in.readLine()) != null) {
                     System.out.println(par); 
                     System.out.println(line);
                      ArrayList Parameter_temp = Utility.getListFromString(line, ",");//Преобразуем в массив
                      for (int i = Parameter_temp.size() - 1; i>= 0; i--){ // Удаляем элементы с четными индексами
                         if (i % 2 != 0) {
                           Parameter_temp.remove(i);  
                         }
                          
                       }
                  
                      result.put(par, Parameter_temp); 
                  }
               }
           }

            
        } catch (IOException ex) {
            Logger.getLogger(VNA_Socket.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                outstream.close();
            } catch (IOException ex) {
                Logger.getLogger(VNA_Socket.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
     
     return result;
 }  
 /**
  * Загрузка файла калибровки
  * @param Path 
  */
 public void LoadCallibration(String Path){
      OutputStream outstream = null;
      try {
            if (client.isClosed()){
                client = new Socket (IP, port) ;
            }
            outstream = client .getOutputStream();
            PrintWriter out = new PrintWriter(outstream);
            out.print("MMEM:LOAD:CHAN1:CAL "+Path+"\n"); // Загружаем файл калибровки
            out.flush();
            
      } catch (IOException ex) {
            Logger.getLogger(VNA_Socket.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                outstream.close();
            } catch (IOException ex) {
                Logger.getLogger(VNA_Socket.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
      
 }
}
