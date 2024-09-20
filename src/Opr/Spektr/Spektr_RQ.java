/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Opr.Spektr;

/**
 * Обеспечивает взаимодействие с базой RQ для резонаторов спектр
 * @author dima
 */
public class Spektr_RQ extends measurej2.Utils.getData{
    
    public Spektr_RQ(String msk, int Quantity, String Filtr_ID){
        
    }
 
/**
 * списывает с заданной мск указанное колоичество блоков

 */   
 public static void RQ_SET(){
     
 }   
 
 /**
  * Удаляет списание блоков с мск

  */
 public static void RQ_OUT(){
     
 }
 
 /**
  * Получает остаток резонаторов в накопителе из БД RQ
  * Из таблицы операции выбираеются строка с кодом 100 и номером мск
  * @param MskCode
  * @return 
  */
 private int getCount(String MskCode){
     int result =0;
     
     return result;
 }
    
}
