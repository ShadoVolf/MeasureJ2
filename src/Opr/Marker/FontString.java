/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Marker;

import Servers.MySql.GetData;
import java.util.HashMap;
import java.util.Vector;



/**
 *
 * @author Dima
 */
public class FontString {
    private final String ConType;
    private final String Host;
    private final int Port;
    private final  String MySqlHost;
    private final String font;
    private final int machine;
    public FontString(int Machine, String Font){
        ConType=measurej2.Options.Options.getConnectionType();
        Host=measurej2.Options.Options.getApplication().get("IP").toString();
        Port=Integer.valueOf(measurej2.Options.Options.getApplication().get("Port").toString());
        MySqlHost=measurej2.Options.Options.getMySQLWrite().get("IP").toString();
        font=Font;
        machine=Machine;
    }
    public  Vector GetFontString(){
        Vector FontString = new Vector();
        GetData t = new GetData("Marker_Fonts",MySqlHost);
        Vector Fields= new Vector();
        Fields.add("Font_Name");
        Fields.add("Type");
        Fields.add("Size");
        Fields.add("Fill");
        Fields.add("Quality");
        Fields.add("Bold");
        Fields.add("italic");
        Fields.add("Wide");
        Fields.add("Aspect");
        HashMap usl = new HashMap();
        usl.put("Sort", "0");
        usl.put("ID", font); 
      
            HashMap v=t.getRow(usl, Fields);
            
            if (v.get("Type").toString().equals("TTF")){
                String f = null;
                if (machine==0){
                    f="TTFONT \""+v.get("Font_Name")+"\","+v.get("Size").toString()+",3,"+v.get("Fill").toString()+","+
                            v.get("Bold").toString()+","+v.get("italic").toString();
                    
                }
                if (machine==1){
                    double ss= Double.valueOf(v.get("Size").toString());
                    ss=(ss/0.21)*10;
                    int i=(int) Math.round(ss);
                    String sx=Double.toString(i/10);
                    
                    f="ttfont \""+v.get("Font_Name")+"\","+sx+","+v.get("Fill").toString()+",3,"+
                            v.get("Bold").toString()+","+v.get("italic").toString();
                }
                FontString.add(f);
            }
            else if(v.get("Type").toString().equals("Vector1")){
                 String f;
                if (machine==0){
                    f="Font \""+v.get("Font_Name")+"\","+v.get("Size").toString()+","+v.get("Wide").toString()+","+
                            v.get("Aspect").toString()+",0";
                    FontString.add(f);
                    
                }
            }
            else if(v.get("Type").toString().equals("Vector2")){
                   String f;
                if (machine==1){
                    f="sa \""+v.get("Font_Name")+"\"";
                    FontString.add(f);
                    f="size "+v.get("Size").toString();
                    FontString.add(f);
                    f="extraspace "+v.get("Wide").toString();
                    FontString.add(f);
                    
                }
            } 
        return FontString;
    }
    public  String GetFontType(){
        String FontType = null;
        GetData t = new GetData("Marker_Fonts", MySqlHost);
        FontType=t.getElement(font,"ID" , "Type");
        return FontType;
    }

    public  String GetCounterString(String N,int TType){
        String counter = null;
        GetData t = new GetData("Marker_Fonts",MySqlHost);
        
        Vector Fields= new Vector();
        Fields.add("Font_Name");
        Fields.add("Type");
        Fields.add("Size");
        Fields.add("Fill");
        Fields.add("Quality");
        Fields.add("Bold");
        Fields.add("italic");
        Fields.add("Wide");
        Fields.add("Aspect");
        HashMap usl = new HashMap();
        usl.put("Sort", "0");
        usl.put("ID", font);   
            HashMap v=t.getRow(usl, Fields);
            double g= Double.valueOf(v.get("Wide").toString())*100;
            String extr=Double.toString(g);
            if (v.get("Type").toString().equals("TTF") & TType==0){
                double ss= Double.valueOf(v.get("Size").toString());
                    ss=(ss/0.21)*10;
                    int i=(int) Math.round(ss);
                    String sx=Double.toString(i/10);
                counter="defcounter \"Counter 1\",type_string, 1, \""+v.get("Font_Name").toString()+"\", "+sx+","+
                        v.get("Fill").toString()+" , 3, 0, "+
               v.get("italic").toString() +", input_serial,\"%fn0y4.3n0n \", \""+N.substring(0,2)+"|\","+ N.substring(2)+",9999,1"; 
            }
            else if (!v.get("Type").toString().equals("TTF") & TType==0){
                counter="defcounter \"Counter 1\",type_string, 0, \""+v.get("Font_Name").toString()+"\", "+v.get("Size").toString()+", 1, 3, 0, "+
               extr +", input_serial,\"%fn0y4.3n0n \", \""+N.substring(0,2)+"|\","+ N.substring(2)+",9999,1";
            }
             else if (!v.get("Type").toString().equals("TTF") & TType==1){
                counter="defcounter \"Counter 1\",type_string, 0, \""+v.get("Font_Name").toString()+"\", "+v.get("Size").toString()+", 1, 3, 0, "+
               extr +", input_serial,\"%fn0y3.3n0n \", \"|\","+ N.substring(2)+",999,1";
            }
             else if (v.get("Type").toString().equals("TTF") & TType==1){
                double ss= Double.valueOf(v.get("Size").toString());
                    ss=(ss/0.24)*10;
                    int i=(int) Math.round(ss);
                    String sx=Double.toString(i/10);
                counter="defcounter \"Counter 1\",type_string, 1, \""+v.get("Font_Name").toString()+"\", "+sx+","+
                        v.get("Fill").toString()+" , 3, 0, "+
               v.get("italic").toString() +", input_serial,\"%fn0y3.3n0n \", \"|\","+ N.substring(2)+",999,1"; 
            }
  
        return counter;
    }

}

