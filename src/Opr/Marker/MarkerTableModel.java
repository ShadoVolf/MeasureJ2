/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Opr.Marker;

import java.util.Vector;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author dima
 */
public class MarkerTableModel extends AbstractTableModel{

    protected static Vector columnHeaders;
    protected static Vector tableData;
     
    
    
   public MarkerTableModel(Vector data,String Type){
        if (Type.equals("Resonator")){
           columnHeaders = new Vector(10);
           columnHeaders.addElement("ID"); 
           columnHeaders.addElement("МСК"); 
           columnHeaders.addElement("Серия"); 
           columnHeaders.addElement("Спецификация"); 
           columnHeaders.addElement("Текст"); 
           columnHeaders.addElement("Начальный номер"); 
           columnHeaders.addElement("Конечный номер"); 
           columnHeaders.addElement("Количество"); 
           columnHeaders.addElement("Дата"); 
           columnHeaders.addElement("Оператор"); 
        }
        else if (Type.equals("Filtr")){
             columnHeaders = new Vector(9);
           columnHeaders.addElement("ID"); 
           columnHeaders.addElement("Фильтр"); 
           columnHeaders.addElement("Исполнение"); 
           columnHeaders.addElement("Количество"); 
           columnHeaders.addElement("Начальный номер"); 
           columnHeaders.addElement("Конечный номер"); 
           columnHeaders.addElement("Месяц/Год"); 
           columnHeaders.addElement("Дата"); 
           columnHeaders.addElement("Оператор"); 
        }
        else if (Type.equals("Interval")){
           columnHeaders = new Vector(5);
           columnHeaders.addElement("ID"); 
           columnHeaders.addElement("Спецификация"); 
           columnHeaders.addElement("МСК"); 
           columnHeaders.addElement("Дата"); 
           columnHeaders.addElement("Оператор");
        }
 
        tableData=data;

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
   public Object getValueAt(int row, int column) {
    Vector rowData = (Vector) (tableData.elementAt(row));
    return rowData.elementAt(column);
  }
    @Override
  public boolean isCellEditable(int row, int column) {
    return false;
  }
    @Override
  public String getColumnName(int column) {
    return (String) (columnHeaders.elementAt(column));
  } 
 public Vector getColumnHeaders(){
     return columnHeaders;
 }
  public void addRow(Object[] g){
      
      
  }   
    
}
