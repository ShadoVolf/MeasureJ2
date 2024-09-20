/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Opr.Measure.Parameters;

/**
 *
 * @author dima
 */
public class Cn_Load {
    private final boolean Cn_t;
    private final double Value;
    
    public Cn_Load(String value){
        
        if (!value.isBlank() & !value.equals("0")){
            Value = Double.parseDouble(value);
            Cn_t = true;   
        }
        else {
            Cn_t = false;
            Value =0;
        }
        
    }
    
    public double getValue(){
        return Value;
    }
    
    public boolean getState(){
        return Cn_t;
    }
    
}
