/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Spektr;

import MSK.PSI.PSI_Numbers;
import Opr.Spektr.Forms.ViewDataFrame;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author dima
 */
public class dataTableModel extends AbstractTableModel {
    protected static ArrayList columnHeaders;
    protected static ArrayList tableData;
    protected static ArrayList dataFields;
    private static HashMap Usl;
    private static ViewDataFrame tt;
    
    public dataTableModel(ArrayList Data,ViewDataFrame main){
        tableData=Data;
        tt=main;
        columnHeaders= new <String>ArrayList(Arrays.asList("N","F-Fном,Гц","R,Ohm","dR,Ohm","Fmax,ppm","Fmin,ppm","Группа F","Группа ТЧХ"));
        dataFields= Options.getPsiFields();
        Usl=Opr.Spektr.Options.getBorders();
     
    }
    
      @Override
  public int getColumnCount() {
    return columnHeaders.size();
  }
    @Override
  public int getRowCount() {
    return tableData.size();
  }    
   @Override
  public String getColumnName(int column) {
    return (String) (columnHeaders.get(column));
  } 
 public ArrayList getColumnHeaders(){
     return columnHeaders;
 }
 public void removeRow(int rowIndex){
     if (rowIndex<tableData.size() & rowIndex!=-1){
        tableData.remove(rowIndex);
        fireTableRowsDeleted(rowIndex,rowIndex);
        tt.chanheValue();
     }
 }
 public ArrayList getData(){
     return tableData;
 }
 public PSI_Numbers getNumbers(){
     PSI_Numbers num = new PSI_Numbers();
     Iterator it= tableData.iterator();
     ArrayList num_ar= new ArrayList();
     while (it.hasNext()){
         HashMap temp= (HashMap)it.next();
         num_ar.add(temp.get("N").toString());
     }
     num.setNumbers(num_ar);
     return num;
 }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        HashMap rowData = (HashMap) (tableData.get(rowIndex));
        if (columnIndex<6){
               switch (dataFields.get(columnIndex).toString()){
                   case "R":
                       if (rowData.get(dataFields.get(columnIndex))!=null){
                              double tt=Double.valueOf(rowData.get(dataFields.get(columnIndex)).toString());
                              return String.valueOf(Math.round(tt));
                       } 
                   case "RR1":
                       if (rowData.get(dataFields.get(columnIndex))!=null){
                              double tt=Double.valueOf(rowData.get(dataFields.get(columnIndex)).toString());
                              tt=Math.round(tt*100);
                              tt=tt/100;
                              return String.valueOf(tt);
                       } 
                     case "Fmax":
                       if (rowData.get(dataFields.get(columnIndex))!=null){
                              double tt=Double.valueOf(rowData.get(dataFields.get(columnIndex)).toString());
                              tt=Math.round(tt*100);
                              tt=tt/100;
                              return String.valueOf(tt);
                       } 
                      case "Fmin":
                       if (rowData.get(dataFields.get(columnIndex))!=null){
                              double tt=Double.valueOf(rowData.get(dataFields.get(columnIndex)).toString());
                              tt=Math.round(tt*100);
                              tt=tt/100;
                              return String.valueOf(tt);
                       } 
                       default:
                           return rowData.get(dataFields.get(columnIndex));
                      
                          }                 
        }
        else {
             var temp=Data.getBlockGroup(rowData);
             return temp[columnIndex-6];
        }
    }
   @Override
 public boolean isCellEditable(int row, int col)
      { 
          if (col==1){
                return true;
          }
          else {
              return false;
          }
      
      }
 
    @Override
 public void setValueAt(Object value, int row, int col) {
     if (col<2){
            HashMap temp=(HashMap)tableData.get(row);
            temp.put(dataFields.get(col).toString(), value);
            fireTableCellUpdated(row, col);
            tt.chanheValue();
     }
     
  } 
}
