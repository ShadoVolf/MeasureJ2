/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Utils;

import java.awt.Color;
import measurej2.Utils.Forms.EnterBarCode_FORM;
import java.awt.Image;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import measurej2.MeasureJ2;

/**
 *
 * @author dima
 */
public class BarCodeEnter_Form extends JFrame implements setBarCode_Int{
public String barcode_Data;
public String prefix;
private EnterBarCode_FORM barCode; 
private JTextField Edt;
public BarCodeEnter_Form(JTextField edt){
    Edt=edt;
}
public BarCodeEnter_Form(){
    
}
    @Override
    public void setBarCode(String barcode) {
       barcode_Data=barcode;
       if (Edt!=null){
           Edt.setText(barcode);
       }
    }
    public String getBarCode(){
        return barcode_Data;
    }
    public void  runForm(){
        
        barCode= new EnterBarCode_FORM(this);
        FormUtility.setTheme(barCode);
        Image image;
        try {
            image = ImageIO.read(MeasureJ2.class.getResourceAsStream("Images/morion32.png"));
             barCode.setIconImage(image);
        } catch (IOException ex) {
            Logger.getLogger(MeasureJ2.class.getName()).log(Level.SEVERE, null, ex);
        }
       barCode.setLocationRelativeTo(null);
        barCode.setVisible(true);  
    }
    
    
}
