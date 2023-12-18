/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Delivery.VP;

import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author dima
 */
public class Protokol {
    private  String Specification;
    private  String ID;
    private  ArrayList GoodNumbers;
    private String temperature;
    public Protokol(HashMap P){
       HashMapToProtokol(P);
    }
    public Protokol(String id, String Type){
        ID=id;
        HashMap pr= new HashMap();
         MSK.PSI.Data h = new MSK.PSI.Data();
        switch (Type) {
            case "VP":
                pr=h.getProtokolVPData(ID);
                break;
            case "PH":
                pr=h.getProtokoPHlData(ID);
                break;
            case "Old":
                pr=h.getProtokoOldlData(ID);
                break;
            default:
                pr=h.getProtokolData(ID);
                break;
        }
      HashMapToProtokol(pr);
        
    }
    private void HashMapToProtokol(HashMap P){
        Specification=P.get("Spc").toString();
        ID=P.get("ID").toString();
        GoodNumbers=(ArrayList)P.get("GoodNumbers");
        if (P.containsKey("Temp")){
            temperature=P.get("Temp").toString();
        }
    }
    public  String getSpc(){
        return Specification;
    }
    public  void setSpc(String Spc){
        Specification=Spc;   
    }
     public  String getID(){
        return ID;
    }
    public  void setID(String id){
        ID=id;   
    }
     public  ArrayList getNumbers(){
        return GoodNumbers;
    }
    public  void setNumbers(ArrayList Numbers){
        GoodNumbers=Numbers;   
    }
     public  String getTemp(){
        return temperature;
    }
    public  void setTemp(String Temp){
        temperature=Temp;   
    }
    public String getSpc_ID_String(){
        return ID+"  "+Specification;
    }
    
    
}
