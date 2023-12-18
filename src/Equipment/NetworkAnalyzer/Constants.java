/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Equipment.NetworkAnalyzer;

import java.util.HashMap;

/**
 *
 * @author dima
 */
public class Constants {
  private static final HashMap ActiveXObjectNames = new HashMap();
  
  static {
      ActiveXObjectNames.put("OBZOR TR1300", "TRVNA.Application");
      ActiveXObjectNames.put("OBZOR 304", "S2VNA.Application");
      ActiveXObjectNames.put("C1209", "S2VNA.Application");
      ActiveXObjectNames.put("S5045", "S2VNA.Application");
      ActiveXObjectNames.put("OBZOR 103", "Obzor103.Application");
      }
  //Список полей для загрузки опция анализатора цепей
  private static final String[] VNA_Fields ={"TR1300_ID","Bar_Code","Path","VNA","Ref","RefCorection","F_Correction"};
  private static final String[] PRS_Fields ={"Type","Serial","Bar_Code"};
  private static final String[] Call_Fields ={"Type","SN","Bar_Code"};
  
  private static final HashMap Options_Fields= new HashMap();
  static {
      Options_Fields.put("TR1300_ID", VNA_Fields);
      Options_Fields.put("VNA_PRS", PRS_Fields);
      Options_Fields.put("VNA_CALL", Call_Fields);
     }
  
  
  public static String getActiveXName(String temp){
      return ActiveXObjectNames.get(temp).toString();
  }
  /**
   * Получение опций полей
   * @return 
   */
  public static HashMap getOptionsFilelds(){
      return Options_Fields;
  }
}
