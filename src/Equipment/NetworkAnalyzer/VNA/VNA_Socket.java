/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Equipment.NetworkAnalyzer.VNA;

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
    private String IP ="127.0.0.1";
    private int port = 5025;
    
   public String getType(){
       String result = null;
        try {
            
            Socket client = new Socket (IP, port) ;
            OutputStream outstream = client .getOutputStream();
            PrintWriter out = new PrintWriter(outstream);
            out.print("*IDN?\n");
            out.flush();
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(client.getInputStream()));
            String temp=in.readLine();
            
            
        } catch (IOException ex) {
            Logger.getLogger(VNA_Socket.class.getName()).log(Level.SEVERE, null, ex);
        }
        return result;
   } 
}
