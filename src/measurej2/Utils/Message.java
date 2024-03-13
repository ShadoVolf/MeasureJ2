/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package measurej2.Utils;

import measurej2.Utils.Forms.warningMesFrame;

/**
 *
 * @author dima
 */
public class Message {
 /**
  * Выводит окнос сообщением 
  * @param text 
  */
    public static void ShowWarning(String text){
        warningMesFrame mes = new warningMesFrame();
        mes.setText(text);
        mes.setLocationRelativeTo(null);
       mes.setVisible(true);
    }
    
}
