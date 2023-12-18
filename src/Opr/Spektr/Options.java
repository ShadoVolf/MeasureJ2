/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Spektr;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import measurej2.Login.LoginData;

/**
 *
 * @author dima
 */
public class Options {
    private static HashMap Groups;

    /**
     *
     * @return Возвращает список полей для таблицы данных спектр
     */
    public static ArrayList getPsiFields(){
        return new <String>ArrayList(Arrays.asList("N","Filtr_Freq","R","RR1","Fmax","Fmin"));
    }

    /**
     *
     * @return Возвращает список полей Spektr_Options
     */
    public static ArrayList getSpektrOptionsFields(){
      return new <String>ArrayList(Arrays.asList("Login_ID","GroupA_Fmin_min","GroupA_Fmin_max","GroupA_Fmax_min","GroupA_Fmax_max","GroupB_Fmin_min","GroupB_Fmin_max",
              "GroupB_Fmax_min","GroupB_Fmax_max","GroupF_1_Min","GroupF_1_Max","GroupF_2_Min","GroupF_2_Max","GroupF_3_Min","GroupF_3_Max","GroupF_4_Min","GroupF_4_Max"));  
    }
    

    /**
     *
     * @return Загружает данные для границ спектр
     */
    private static HashMap loadBorders(){
        Data t = new Data();
        Groups=t.LoadBoarders(LoginData.getUserID()); // Загружаем границы для текукщего пользователя
        if (Groups.isEmpty()){ // проверяем наличие границ
            Groups=t.LoadBoarders(0); // Загружаем границы по умолчанию
        }
        return Groups;
    }

    /**
     * Сохраняет данные границ для данного пользоватяля в БД
     */
    private static void SaveBorders(){
        Data t = new Data();
        HashMap temp=t.LoadBoarders(LoginData.getUserID());
        if (temp.isEmpty()){
            t.InsertBorders(Groups);
        }
        else {
            t.UpdateBorders(Groups);
        }
        
    }

    /**
     *
     * @return Возвращает границы для комплекта спектр.
     */
    public static HashMap getBorders(){
        if (Groups!=null){
            return Groups;
        }
        else {
            return loadBorders();
        }
    }
    
    /**
     * Устанавливает значение границ спектр
     * @param Borders  границы
     */
    public static void setBorders(HashMap Borders){
        Groups=Borders;
        Groups.put("Login_ID", LoginData.getUserID());
        SaveBorders();
    }
    
}
