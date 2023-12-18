/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Opr.Marker;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import javax.swing.ImageIcon;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author dima
 */
public class MarkerControlTableModel extends AbstractTableModel{
    protected  ArrayList columnHeaders;
    protected  ArrayList tableData;
    private final ArrayList DBHeaders;
    
    public MarkerControlTableModel(ArrayList Data){
           String[] temp=new String[]{"№","Номенклатура", "Мск", "Дата добавления","Маркировка","Принять"};
           String[] BDHeadersStr=new String[]{"ID","Nomenklatura", "MSK", "AddDate","View","Status"};
           DBHeaders =  new ArrayList(Arrays.asList(BDHeadersStr));
           columnHeaders= new ArrayList(Arrays.asList(temp));
           tableData=Data;
           for (Object row:Data){
               HashMap tempRow=(HashMap)row;
               ImageIcon tempImage = new ImageIcon((byte[])tempRow.get("View"));
               tempRow.put("View", tempImage);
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

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
                 HashMap temp = (HashMap) tableData.get(rowIndex);
                 if (columnIndex<5){
                    return temp.get(DBHeaders.get(columnIndex));
                 }
                 else {
                     return temp.get("Status").toString().equals("1");
                     
                 }
    }
    @Override
    public String getColumnName(int col) {
        return columnHeaders.get(col).toString();
    }
    @Override
    public void setValueAt(Object value, int row, int col){
       HashMap temp = (HashMap) tableData.get(row);
       if (col<5){
         temp.put(DBHeaders.get(col), value);
            tableData.set(row, temp);
       }
       else {
           int vboll;
           if (value.toString().equals("true")){
              vboll=1; 
           }
           else {
              vboll=0; 
           }
           temp.put("Status", vboll);
       }
    }
    // Получение класса столбца (для столбца с флажками возвращаем Boolean.class)
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        switch (columnIndex) {
            case 5:
                return Boolean.class; // Устанавливаем столбец с флажками (checkbox)
            case 4:
                return ImageIcon.class;
            default:
                return super.getColumnClass(columnIndex); // Иначе используем стандартную модель для других столбцов
        }
    }
    
      // Возможность редактирования ячеек (для столбца с флажками только true/false)
    @Override
    public boolean isCellEditable(int row, int col) {
        return col == 5; // Разрешаем редактирование только столбца с флажками
    }
}
