/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Delivery;

import java.util.HashMap;

/**
 *
 * @author dima
 */
public class Resonator {
   private String Number;
   private HashMap Data;
   public Resonator(){
    Data= new HashMap();
    }
   public String getNumber(){return Number;}
   public void setNumber(String number){Number=number;}
   public HashMap getData() {return Data;}
   public void setData(HashMap data){Data=data;}  
}
