/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Login;

import java.util.HashMap;

/**
 *
 * @author dima
 */
public class LoginData {
    
 private static String UserLogin;
 private static String FullName;
 private static int AccessLevel;
 private static int User_ID;
 private static HashMap UserRoleData;
 
    /**
     *
     * @return Возвращает login пользователя
     */
    public static String getUserLogin(){
     return UserLogin;
 }

    /**
     * Устанавливает данные пользователя
     * @param User
     */
    public static void setUserLogin(HashMap User){
     UserLogin=User.get("Name").toString();
     FullName=User.get("Fname").toString()+" "+User.get("NName").toString();
     if (User.get("PName")!=null){
         if (!User.get("PName").toString().equals("")){
             FullName=FullName+" "+User.get("PName").toString();
         }
     }
     AccessLevel=Integer.parseInt(User.get("AccessLevel").toString());
     User_ID=Integer.parseInt(User.get("ID").toString());
      
 }

    /**
     *
     * @return Возвращает полное имя пользователя
     */
    public static String getUserFullName(){
     return FullName;
 }

    /**
     *
     * @return Возвращает уровень доступа пользователя
     */
    public static int getAccessLevel(){
     return AccessLevel;
 }
    
    /**
     *
     * @return Возвращает ID пользователя
     */
    public static int getUserID(){
        return User_ID;
    }
    /**
     * Возвращает список данных для роли пользователя если
     * они отсутсвуют то запращивает их из БД 
     * @return 
     */
    public static HashMap getRole(){
        if (UserRoleData==null){
            Auth at = new Auth();
            UserRoleData=at.getRoleData(String.valueOf(User_ID));
        }
        else {
            if (UserRoleData.isEmpty()){
                Auth at = new Auth();
               UserRoleData=at.getRoleData(String.valueOf(User_ID)); 
            }
        }
        return UserRoleData;
    }
    
    
}
