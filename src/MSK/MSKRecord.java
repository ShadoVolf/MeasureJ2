/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package MSK;

import MSK.PSI.PSI_Numbers;
import Opr.Spektr.Data;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;
import measurej2.Login.LoginData;
import measurej2.Utils.DB.Append;
import measurej2.Utils.RQ_Unit;

/**
 *
 * @author dima
 */
public class MSKRecord {
  private MskName Name;
  private MskNomenklature Nomenkl;
  private MskSpecification Spc;
  private HashMap MarkerNumbers;
  private String Measure_ID;
  private PSI_Numbers Numbers;
  
  public MSKRecord(String MSK_Name){
      Name= new MskName();
      Nomenkl= new MskNomenklature();
      Spc= new MskSpecification();
      Numbers= new PSI_Numbers();
      setMSK(MSK_Name);
  }
  
  public void setName(String Name_str){
      Name.setName(Name_str);
  }
  public void setCode(String Msk_Code){
      Name.setCode(Msk_Code);
  }
  public void setMSK(String temp){
      if (temp.contains("-")){
          setName(temp);
      }
      else {
        setCode(temp);  
      }
    Nomenklatura.RQ.Data t = new Nomenklatura.RQ.Data();
   Nomenkl.setCode(t.getNomeenklaturaCodeByID(Name.getCode()));
   MSK.PSI.Data h = new MSK.PSI.Data();     
     HashMap Marker=h.getMarkerID(Name.getName());
     if (Marker.size()>0){
        setMarkerNumbers(Marker.get("Begin").toString(),Marker.get("End").toString());
     }
  }
  public void setSpc(String Specification){
      Spc.setName(Specification);
  }
  public void setMarkerNumbers(String begin,String end){
      MarkerNumbers= new HashMap();
      MarkerNumbers.put("Begin", begin);
      MarkerNumbers.put("End", end);
  }
 public String getMskName(){
     if (!Name.getName().isBlank()){
        return Name.getName(); 
     }
      else {
         return "";
     }
 }
 public String getMskCode(){
     if (!Name.getCode().isBlank()){
        return Name.getCode(); 
     }
      else {
         return "";
     }
 }
 public String getFullName(){
     if (!Name.getCode().isBlank()& !Name.getName().isBlank()){
         return "МСК "+Name.getName()+" Код ("+Name.getCode()+")";
     }
     else {
        return "Данные отсутсвуют"; 
     }
 }
  public String getMarkerNumbersStr(){
      if (MarkerNumbers.size()>0){
          return MarkerNumbers.get("Begin").toString()+"..."+MarkerNumbers.get("End").toString();
      }
      else {
        return "Данные отсутсвуют"; 
     }
  }
  public String getMarkerNumbersFUllStr(){
      return "Номера маркировки "+getMarkerNumbersStr();
  }
  public HashMap getMarkerNumbers(){
      return MarkerNumbers;
  }
  public String getNomName(){
      if (!Nomenkl.getName().isBlank()){
          return Nomenkl.getName();
      }
      else {
         return "";  
      }
  }
   public String getNomCode(){
      if (!Nomenkl.getCode().isBlank()){
          return Nomenkl.getCode();
      }
      else {
         return "";  
      }
  }
   public String getNomFull(){
       if(!Nomenkl.getName().isBlank() & !Nomenkl.getCode().isBlank()){
           return "Номенклатура "+Nomenkl.getName()+" Код("+Nomenkl.getCode()+")";
       }
       else {
         return "Данные отсутсвуют";  
      }
   }
   public String getSpcName(){
       if (!Spc.getName().isBlank()){
           return Spc.getName();
       }
       else {
           return "";
       }
   }
   public String getSpcCode(){
       if (!Spc.getCode().isBlank()){
           return Spc.getCode();
       }
       else {
           return "";
       }
   }
   public String getMeasureID(){
       return Measure_ID;
   }
   public void setMeasureID(String ID){
       Measure_ID=ID;
       MSK.PSI.Data d = new MSK.PSI.Data();
       HashMap data=d.getProtokolData(ID);
       if (data.size()>0){
           if (data.get("Spc")!=null){
               setSpc(data.get("Spc").toString());
           }
           ArrayList nums=(ArrayList)data.get("GoodNumbers");
           if(nums.size()>0){
               Numbers.setNumbers(nums);
           }
       }
   }
   public String getNumbers(){
       if (Numbers.getCount()>0){
            return Numbers.getStr();
       }
       else {
           return "";
       }
   }
   public String getNumbersCount(){
       String result;
       int count=Numbers.getCount();
       result=String.valueOf(count);
       return result;
   }
   public String SaveToSpektr(){
       String result;
       HashMap data= new HashMap();
       data.put("MSK", Name.getName());
       data.put("MSK_ID", Name.getCode());
       data.put("Spc_ID", Spc.getCode());
       data.put("Measure_ID", Measure_ID);
       data.put("Nom_ID", Nomenkl.getCode());
       data.put("Numbers", Numbers.getStr());
       data.put("Count", Numbers.getCount());
       data.put("Nominal", Nomenkl.getNominal());
       data.put("Date_add", Utils.Utyl.getDate());
       data.put("User", LoginData.getUserLogin());
       Opr.Spektr.Data ff = new Opr.Spektr.Data();
       
       if (!ff.testMSKTable(Name.getCode())){
           Append ap1=new Append("Spektr_MSK");
          Vector temp= new Vector();
          temp.addElement(data);
         ap1.SaveTODB(temp); 
         result="МСК добавлена";
         Data tt = new Data();
         String mes ="МСК добавлена в БД "+Name.getName()+" Количество="+Numbers.getCount()+"  ID="+Measure_ID+"  Номера  ("+Numbers.getStr()+")";
         tt.log_to_bd(mes);
         
       }
       else {
           result="МСК уже присутсвует в БД";
       }
      
      Name= new MskName();
      Nomenkl= new MskNomenklature();
      Spc= new MskSpecification();
      Numbers= new PSI_Numbers();
      MarkerNumbers= new HashMap();
      Measure_ID="";
      return result;
   }
}
class MskSpecification extends RQ_Unit{

    @Override
    public String getCodeByName() {
        Nomenklatura.PSI.Data t = new Nomenklatura.PSI.Data();
        return t.getIDBySpc(getName());
    }

    @Override
    public String getNameByCode() {
        Nomenklatura.PSI.Data t = new Nomenklatura.PSI.Data();
        return t.getSpcByID(getCode());
    }
    
    
}
class MskNomenklature extends RQ_Unit{
private String Nominal;
    @Override
    public String getCodeByName() {
           if (!getName().isBlank()){
            Nomenklatura.RQ.Data t = new Nomenklatura.RQ.Data();
            String result=t.getNomeenklaturaCode(getName());
            Nominal=t.getNominalByID(result);
            return result;
        }
        else {
            return "";
             }
    }

    @Override
    public String getNameByCode() {
        if (!getCode().isBlank()){
            Nomenklatura.RQ.Data t = new Nomenklatura.RQ.Data();
            Nominal=t.getNominalByID(getCode());
            return t.getNomeenklaturaName(getCode());
        }
        else {
            return "";
             }
    }
  public String getNominal(){
      if (!Nominal.isBlank()){
        return Nominal;
      }
      else {
          return "";
      }
  }
    
}
class MskName extends RQ_Unit{

    @Override
    public String getCodeByName() {
        if (!getName().isBlank()){
            MSK.RQ.Data t = new MSK.RQ.Data();
            return t.getMskCode(getName());
        }
        else {
            return "";
             }
    }

    @Override
    public String getNameByCode() {
        if (!getCode().isBlank()){
            MSK.RQ.Data t = new MSK.RQ.Data();
            return t.getMskReal(getCode());
        }
        else {
            return "";
             } 
    }
    
}