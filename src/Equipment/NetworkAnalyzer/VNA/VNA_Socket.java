/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Equipment.NetworkAnalyzer.VNA;

import Opr.Measure.Parameters.Spc_Scan_Options;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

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
            if (client.isClosed()){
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
    * Устанавливает параметры для сканирования прибора
    * @param data 
    */
  public void setScan(Spc_Scan_Options data){
            OutputStream outstream = null;
        try {
            if (client.isClosed()){
                client = new Socket (IP, port) ;
            }
            outstream = client .getOutputStream();
            PrintWriter out = new PrintWriter(outstream);
            String start = "SENS:FREQ:STAR "+data.getValue("Start")+ "\n";
            out.print(start);
            out.print("SENS:FREQ:STOP "+data.getValue("End")+ "\n");
            out.print("SENS:SWE:POIN "+data.getValue("Point")+ "\n");
            out.print("SENS:BWID "+data.getValue("Filtr")+ "\n");
            out.print("SENS:SWE:POIN:TIME "+data.getValue("Delay")+ "\n");
            //out.print("SOUR:POW"+data.getValue("Filtr")+ "\n");
            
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
