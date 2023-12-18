/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Spektr;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author dima
 */
public class Komplekt_TableModel extends AbstractTableModel{
   protected ArrayList Data;
   private final ArrayList columnHeaders;
   private final ArrayList DataHeaders;
   
   public Komplekt_TableModel(ArrayList data){
       columnHeaders= new <String>ArrayList(Arrays.asList("ID","Номер комплекта","Дата","Серийный номер"));
       DataHeaders= new <String>ArrayList(Arrays.asList("ID","Type","DateTime","Serial_N"));
       Data=data;
   }
    @Override
    public int getRowCount() {
        return Data.size();
    }

    @Override
    public int getColumnCount() {
       return columnHeaders.size();
    }
       @Override
  public String getColumnName(int column) {
    return (String) (columnHeaders.get(column));
  } 

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        String result = "";
        HashMap temp=(HashMap)Data.get(rowIndex);
        String Col=DataHeaders.get(columnIndex).toString();
        if (temp.containsKey(Col)){
            if (temp.get(Col)!=null){
                result=temp.get(Col).toString();
            }
            else {
               result=""; 
            }
        }
        else {
            result="";
        }
        return result;
    }
    
}
