/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MSK.PSI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


/**
 * Класс для работы с массивами номеров и преобразование их в строку и наоборот
 * @author dima
 */
public class PSI_Numbers {
    private ArrayList Numbers; // массив номеров
   
    /**
     *
     * @return Возхвращает массив номеров
     */
    public ArrayList getNumbers(){
       return Numbers;         
   } 
   
    /**
     *
     * @return Возвращает число номеров в массиве
     */
    public int getCount(){  
        if (Numbers !=null){
            return Numbers.size();
        }
        else {
            return 0;
        }
   }

    /**
     *
     * @return Возвращает строку с номерами с разделителем табуляция
     */
    public String getStr(){
       StringBuilder sb= new StringBuilder(); 
       if (Numbers != null){
           if (!Numbers.isEmpty()){
               Numbers.stream().map((s) -> {
               sb.append(s.toString());
               return s;
                }).forEachOrdered((Object _item) -> {
                sb.append("\t");
                }); 
           }
       }
       else{
           System.err.print("Номера не найдены");
       }
      
       return sb.toString();
    }

    /**
     *
     * @param temp Задает массив номеров 
     */
    public void setNumbers(ArrayList temp){
       Numbers=temp;
   }

    /**
     *
     * @param temp  Задает массив номеров с разделителем табуляция
     */
    public void setNumbers(String temp){
       List<String> List = new ArrayList<>(Arrays.asList(temp.split("\\s+")));
       Numbers=(ArrayList) List;
   }
    
    /**
     * Удаляет номер резоантора из массива
     * @param N -  номер резонатора
     */
    public void deleteNumber(String N){
       if (Numbers != null){
            if (Numbers.contains(N)){
                Numbers.remove(Numbers.indexOf(N));
            }
       }
       else{
           System.err.println("Номер "+N + "не найден");
       }
        
    }

    /**
     * Добавляет номер в массив
     * @param N -  номер резонатора
     */
    public void addNumber(String N){
        if (!Numbers.contains(N)){
            Numbers.add(N);
        }
    }
   
}
