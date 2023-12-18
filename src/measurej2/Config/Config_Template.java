/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Config;

import static ConfigUtils.Config_Template.getTemplate;
import ConfigUtils.ReadConfig;
import ConfigUtils.WriteConfig;


/**
 *
 * @author dima
 */
public class Config_Template {
   
    public static void CreateConfig(){
        boolean result=ReadConfig.TestConfig("21", "Measure", "");
        if (!result){
        WriteConfig temp = new WriteConfig("Measure","");
        temp.CreateFromTemplate(getTemplate("21"));
        }
        
    }
    public  static  void CreateMarkerConfig(){
        WriteConfig temp = new WriteConfig("Marker","");
        temp.CreateFromTemplate(getTemplate("Marker"));
    }
}
