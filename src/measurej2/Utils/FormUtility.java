/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package measurej2.Utils;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 *
 * @author dima
 */
public class FormUtility {
    /**
     * Заполняте комбо бокс значениями из Листа
     * @param Box
     * @param list 
     */
      public static void setCombo(JComboBox Box, List list){
        Box.removeAllItems();
        for (Object t:list){
            Box.addItem(t.toString());
        }
    }
      /**
       * Заполняет Jlist значениями из arraylist
       * @param Box
       * @param list 
       */
     public static void setList(JList Box, List list){
        DefaultListModel<String> listModel = new DefaultListModel<>(); 
        for (Object t:list){
            listModel.addElement(t.toString());
        }
        Box.setModel(listModel);
    }  
      /**
       * Устанавливает темную тему для указанной формы
       * @param frm 
       */
      public static void setTheme(JFrame frm){
            UIManager.put( "control", new Color( 128, 128, 128) );
  UIManager.put( "info", new Color(128,128,128) );
  UIManager.put( "nimbusBase", new Color( 18, 30, 49) );
  UIManager.put( "nimbusAlertYellow", new Color( 248, 187, 0) );
  UIManager.put( "nimbusDisabledText", new Color( 128, 128, 128) );
  UIManager.put( "nimbusFocus", new Color(115,164,209) );
  UIManager.put( "nimbusGreen", new Color(176,179,50) );
  UIManager.put( "nimbusInfoBlue", new Color( 66, 139, 221) );
  UIManager.put( "nimbusLightBackground", new Color( 18, 30, 49) );
  UIManager.put( "nimbusOrange", new Color(191,98,4) );
  UIManager.put( "nimbusRed", new Color(169,46,34) );
  UIManager.put( "nimbusSelectedText", new Color( 255, 255, 255) );
  UIManager.put( "nimbusSelectionBackground", new Color( 104, 93, 156) );
  UIManager.put( "text", new Color( 230, 230, 230) );
  try {
    for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
      if ("Nimbus".equals(info.getName())) {
          javax.swing.UIManager.setLookAndFeel(info.getClassName());
          break;
      }
    }
  } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException e) {
  }
  SwingUtilities.updateComponentTreeUI(frm);
  frm.pack();
      }
 /**
  * Ищет все элементы списка включающие заданную строку
  * @param jList - исходный лист
  * @param searchString - строка поиска
  * @return  Список найденных элементов
  */     
 public static List<String> findElementsContainingString(JList<String> jList, String searchString) {
        List<String> foundElements = new ArrayList<>();
        
        for (int i = 0; i < jList.getModel().getSize(); i++) {
            String element = jList.getModel().getElementAt(i);
            if (element.contains(searchString)) {
                foundElements.add(element);
            }
        }
        
        return foundElements;
    }
}
