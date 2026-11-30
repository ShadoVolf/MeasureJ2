/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Spektr;



import Opr.Spektr.Forms.SelectMSKForm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author dima
 */
public class BR_TableModel extends AbstractTableModel{
    protected  ArrayList columnHeaders;
    protected  ArrayList tableData;
    private final String Type;
    private Komplekt komplekt;
    private SelectMSKForm Main;
    
    public BR_TableModel(Komplekt Data, int BR_N, String Type, SelectMSKForm main){
        komplekt=Data;
        Main=main;
        tableData=Data.getBR(String.valueOf(BR_N));
        this.Type=Type;
        if (Type.equals("Cn")){
            columnHeaders= new <String>ArrayList(Arrays.asList("j","№","№ Блока","Cn, пФ","№","№ Блока","Cn, пФ" ));
        }
        else if (Type.equals("MSK")){
             columnHeaders= new <String>ArrayList(Arrays.asList("j","№","№ Блока","МСК","№","№ Блока","МСК" ));
        }
    }
    @Override
    public int getRowCount() {
        return tableData.size();
    }

    @Override
    public int getColumnCount() {
        return columnHeaders.size();
    }
private String getBlok(HashMap data, String type){
       String result;
        HashMap Blok=(HashMap)data.get(type);
                if (Blok!=null){
                    if (!Blok.isEmpty()){
                        result=Blok.get("N").toString();
                    }
                    else {
                        result="-----";
                    }
                }
                else if ((Boolean)data.get("Exist")){
                    result="-----";
                }
                else {
                   result=""; 
                }
       return result;
   }
   private String getMsk(HashMap data, String type){
       String result;
       HashMap Blok=(HashMap)data.get(type);
                if (Blok!=null){
                    if (Blok.containsKey("Note")){
                        if (Blok.get("Note")!=null){
                          result=Blok.get("MSK").toString()+"("+Blok.get("Note").toString()+")";  
                        }
                        else {
                           result=Blok.get("MSK").toString(); 
                        }
                    }
                    else {
                       result=Blok.get("MSK").toString(); 
                    }
                    
                }
                else {
                    result="--------";
                }
       return result;
   }
    private String getCn(HashMap data, String type){
       String result;
       HashMap Blok=(HashMap)data.get(type);
                if (Blok!=null){
                    if (!Blok.isEmpty()){
                        result=Blok.get("Cn").toString();
                    }
                    else {
                        result = "---";
                    }
                }
                else {
                    result="0";
                }
       return result;
   }
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        HashMap temp=(HashMap)tableData.get(rowIndex);
        String result;
        switch (columnIndex){
            case 0:
                result=temp.get("Position").toString();
                break;
            case 1:
                result=String.valueOf(rowIndex+1);
                break;
            case 2:
                result=getBlok(temp,"Blok1");  
                break;
            case 3:
                if (Type.equals("Cn")){
                    result=getCn(temp,"Blok1");
                }
                else {
                   result=getMsk(temp,"Blok1"); 
                }
                break;
            case  4:
                result=String.valueOf(rowIndex+12);
                break;
            case 5:
                result=getBlok(temp,"Blok2");  
                break;
            case 6:
                  if (Type.equals("Cn")){
                    result=getCn(temp,"Blok2");
                }
                else {
                   result=getMsk(temp,"Blok2"); 
                }
                break; 
             default:
                result="";
                break;
        }
        return result;
    }
     @Override
  public String getColumnName(int column) {
    return (String) (columnHeaders.get(column));
  } 
    @Override
  public boolean isCellEditable(int row, int col)
      { 
        if (Type.equals("Cn")){  
            return col==2 || col==3 || col==5 || col==6;
        }
        else {
           return col==2 || col==5; 
        }
      
      }
  private void setN(HashMap data, String type, String N){
           HashMap Blok=(HashMap)data.get(type);
              if (Blok==null){
                   Blok= new HashMap();
               }
              if (komplekt.changeResonator(N, data.get("Position").toString(), type)){ // Меняем резонатор в комплекте
                 //MSK.PSI.Data dat= new MSK.PSI.Data ();
                 //String MSK=dat.getMskfromMarker(N);
                 Blok.put("N", N);
                 HashMap blok=(HashMap)komplekt.getBlok(data.get("Position").toString()); // Получаем измененный блок
                 HashMap blokN=(HashMap)blok.get(type);
                 Blok.put("MSK", blokN.get("MSK").toString()); // Меняем номер резоантора
                 Blok.put("Cn", blokN.get("Cn").toString());
                 data.put(type, Blok); 
                 Main.AppendLogText("Заменен номер резонатора на позиции "+data.get("Position").toString());
                 Main.AppendLogText("Новый резонатор № "+N);
              }
              else {
                Main.AppendLogText("Резонатор № "+N+"  не найден в таблице Спектр");  
              }
              
  }
  private void setCn(HashMap data, String type, String Cn){
       HashMap Blok=(HashMap)data.get(type);
       if (Blok!=null){
           Blok.put("Cn",Cn);
           data.put(type, Blok);   
       }
      
  }
    @Override
 public void setValueAt(Object value, int row, int col) {
        HashMap temp=(HashMap)tableData.get(row);
        if ((Boolean)temp.get("Exist")){
           switch (col){
           case 2:
               setN(temp,"Blok1",value.toString());
               break; 
           case 5:
               setN(temp,"Blok2",value.toString());
               break;
           case 3:
               setCn(temp,"Blok1",value.toString());
               break;
           case 6:
              setCn(temp,"Blok2",value.toString());
               break;   
            }
        }
       
     this.fireTableDataChanged();
  } 
}
