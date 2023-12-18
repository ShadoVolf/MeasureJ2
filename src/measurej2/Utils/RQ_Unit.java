/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Utils;

/**
 *
 * @author dima
 */
public abstract class RQ_Unit {
  private String Name="";
  private String Code="";
  private String Prefix="";
  
  public void setName(String temp){
      Name=temp;
      String tt=getCodeByName();
      if (!tt.isBlank()){
           Code=tt;
       }
  }
  public String getName(){
      return Name;
  }
  public void setCode(String code){
      Code=code;
      String tt=getNameByCode();
      if (!tt.isBlank()){
        Name=tt;
      }
  }
  public String getCode(){
      return Code;
  }
  public void setPrefix(String temp){
      Prefix=temp;
  }
  public String getPrefix(){
      return Prefix;
  }
  public String getFullCode(){
      return Prefix+Code;
  }
  public void setFullCode(String temp){
      Prefix=temp.substring(0, 2);
      Code=temp.substring(3);
  }
  public abstract String getCodeByName();
  public abstract String getNameByCode();

  
}
