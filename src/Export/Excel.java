/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Export;

import Opr.Spektr.Komplekt;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


/**
 *
 * @author dima
 */

public class Excel {
    /**
     * Запись в Excel файл 
     * @param dataMap
     * @param fileName 
     */
    public static void writeToExcel(Map<String, String> dataMap, String fileName) {
        Workbook workbook = new XSSFWorkbook();
        org.apache.poi.ss.usermodel.Sheet sheet = workbook.createSheet("Data");

        int rownum = 0;
        for (Map.Entry<String, String> entry : dataMap.entrySet()) {
            Row row = sheet.createRow(rownum++);
            row.createCell(0).setCellValue(entry.getKey());
            row.createCell(1).setCellValue(entry.getValue());
        }

        try {
            try (FileOutputStream outputStream = new FileOutputStream(fileName)) {
                workbook.write(outputStream);
                workbook.close();
            }
            System.out.println("Data has been written to Excel file successfully.");
        } catch (IOException e) {
        }
    } 
  /**
   * Формирует ячейки для блоков спектра и задает им стиль
   * @param sheet
   * @param style
   * @param style1
   * @param count  число ячеек таблицы в блоке -1
   */  
   private static void setCellDataStyleSpektr(org.apache.poi.ss.usermodel.Sheet sheet,CellStyle style,CellStyle style1 ,int count){
         //Создаем ячейки и задаем им стиль
        for (int k = 0; k<11;k++){
            Row grow = sheet.createRow(k+3);
            for (int kk = 0; kk<4;kk++){
                Cell cell = grow.createCell(kk*count);
                cell.setCellStyle(style1);
                for (int kkk=1; kkk<count; kkk++){
                   Cell cell1 = grow.createCell(kk*count+kkk);
                   cell1.setCellStyle(style); 
                }
            }
            
        } 
   }
   /**
    * Записывает в лист Excel заголовки для данных спектр
    * @param sheet
    * @param style
    * @param count 
    */
   private static void setHeaderSpektr(org.apache.poi.ss.usermodel.Sheet sheet,CellStyle style,int count,int Count_Rep, String[] str, int BR_N){
          Row Headrow = sheet.getRow(2);
          Headrow.createCell(BR_N*count).setCellValue("j");
          Cell celH = Headrow.getCell(BR_N*count);
          celH.setCellStyle(style);
          //записыввем заголовк и номера строк
          ArrayList<String> head = new ArrayList(Arrays.asList(str));
          for (int j=0; j<Count_Rep; j++){
              int count_col=0;
             for (String s:head){
                 Headrow.createCell(BR_N*count+j*head.size()+count_col+1).setCellValue(s);
                 Cell celH1 = Headrow.getCell(BR_N*count+j*head.size()+count_col+1);
                 celH1.setCellStyle(style);
                 count_col++;
             }
             // Номера строк
              for (int k = 0; k<11;k++){
                     Row DataRow = sheet.getRow(k+3);
                     DataRow.getCell(BR_N*count+j*head.size()+1).setCellValue(String.valueOf(k+1+j*11));
                } 
          }
   }
   /**
    * Запись в Excel данных комплекта спектра
    * @param data - Komplekt
    * @param fileName  - имя файла
    */ 
   public static void writeToExcel(Komplekt data, String fileName) {
       Workbook workbook = new XSSFWorkbook();
       //Стиль основных ячеек
            Font fontAll = workbook.createFont();
            fontAll.setFontName("Calibri");
            fontAll.setFontHeightInPoints((short) 7);
            CellStyle style = workbook.createCellStyle();
            style.setAlignment(HorizontalAlignment.CENTER); // Выравнивание по центру
            style.setBorderTop(BorderStyle.THIN);
            style.setBorderRight(BorderStyle.THIN);
            style.setBorderBottom(BorderStyle.THIN);
            style.setBorderLeft(BorderStyle.THIN);
            style.setFont(fontAll);
          //Стиль основных ячеек
            CellStyle style1 = workbook.createCellStyle();
            style1.setAlignment(HorizontalAlignment.CENTER); // Выравнивание по центру
            style1.setBorderTop(BorderStyle.THIN);
            style1.setBorderRight(BorderStyle.THIN);
            style1.setBorderBottom(BorderStyle.THIN);
            style1.setBorderLeft(BorderStyle.THIN); 
            style1.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            style1.setFillPattern(FillPatternType.SOLID_FOREGROUND);
       //Стиль заголовка
       // Создаем шрифт
            Font font = workbook.createFont();
            font.setFontName("Calibri");
            font.setFontHeightInPoints((short) 12);
            
            CellStyle styleHeader = workbook.createCellStyle();
            styleHeader.setFont(font);
            styleHeader.setAlignment(HorizontalAlignment.CENTER); // Выравнивание по центру
            styleHeader.setBorderTop(BorderStyle.THICK);
            styleHeader.setBorderRight(BorderStyle.THICK);
            styleHeader.setBorderBottom(BorderStyle.THICK);
            styleHeader.setBorderLeft(BorderStyle.THICK);
            styleHeader.setFillForegroundColor(IndexedColors.BLUE_GREY.getIndex());
            styleHeader.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        //Стиль заголовка колонок
       // Создаем шрифт
            Font font1 = workbook.createFont();
            font1.setFontName("Calibri");
            font1.setFontHeightInPoints((short) 7);
            
            CellStyle styleColHeader = workbook.createCellStyle();
            styleColHeader.setFont(font1);
            styleColHeader.setAlignment(HorizontalAlignment.CENTER); // Выравнивание по центру
            styleColHeader.setBorderTop(BorderStyle.THIN);
            styleColHeader.setBorderRight(BorderStyle.THIN);
            styleColHeader.setBorderBottom(BorderStyle.THIN);
            styleColHeader.setBorderLeft(BorderStyle.THIN);
            styleColHeader.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
            styleColHeader.setFillPattern(FillPatternType.SOLID_FOREGROUND);    
            
            
       String[] str = new String[]{"№ поз.","№ блока","Cп, пФ"};
        String[] str1 = new String[]{"№ поз.","№ МСК"};
         String[] str2 = new String[]{"№ поз.","Номинал, кГц"};
        org.apache.poi.ss.usermodel.Sheet sheet = workbook.createSheet("Спектр Блоки");
        org.apache.poi.ss.usermodel.Sheet sheet1 = workbook.createSheet("Спектр МСК");
        org.apache.poi.ss.usermodel.Sheet sheet2 = workbook.createSheet("Спектр Частоты");
        org.apache.poi.ss.usermodel.Sheet sheet3 = workbook.createSheet("Списание МСК");
        Row row = sheet.createRow(0);
        row.createCell(0).setCellValue("Таблица подбора блоков с п.э.  Для ФП2Р1-731-___  №___");
        
        Row row1 = sheet1.createRow(0);
        row1.createCell(0).setCellValue("Таблица подбора блоков с МСК.  Для ФП2Р1-731-___  №___");
        
        Row row2 = sheet2.createRow(0);
        row2.createCell(0).setCellValue("Таблица подбора блоков с частотами.  Для ФП2Р1-731-___  №___");
        //Создание листа списания МСК
        Row row3 = sheet3.createRow(0);
        row3.createCell(0).setCellValue("Таблица списания МСК");
        Row row3Head = sheet3.createRow(1);
        //Создаем заголовки
        Cell cell3 = row3Head.createCell(0);
        cell3.setCellValue("№№");
        cell3.setCellStyle(styleHeader);
        cell3 = row3Head.createCell(1);
        cell3.setCellValue("МСК");
        cell3.setCellStyle(styleHeader);
        cell3 = row3Head.createCell(2);
        cell3.setCellValue("Количество, шт.");
        cell3.setCellStyle(styleHeader);
        cell3 = row3Head.createCell(3);
        cell3.setCellValue("Номера");
        cell3.setCellStyle(styleHeader);
        sheet3.setColumnWidth(1, 15*256);
        sheet3.setColumnWidth(2, 20*256);
        sheet3.setColumnWidth(3, 100*256);
        //Добавляем данные
        HashMap blocks =  data.getBloks();
        Iterator it = blocks.entrySet().iterator();
        HashMap MskList = new HashMap();
        while (it.hasNext()){
            Map.Entry blok_en= (Map.Entry)it.next();
            HashMap temp=(HashMap)blok_en.getValue();
            HashMap block1 = (HashMap)temp.get("Blok1");
            if (block1!=null){
                if (block1.containsKey("MSK")){
                    HashMap tempMsk = new HashMap();
                    tempMsk.put("MSK", block1.get("MSK").toString());
                    if (MskList.containsKey(block1.get("MSK").toString())){
                        HashMap tempCount = (HashMap)MskList.get(block1.get("MSK").toString());
                        double count = Double.parseDouble(tempCount.get("Count").toString());
                        count++;
                        tempMsk.put("Count", String.valueOf(count));
                        String Numbers = tempCount.get("Numbers").toString();
                        Numbers = Numbers+ ", "+block1.get("N").toString();
                        tempMsk.put("Numbers", Numbers);
                    }
                    else {
                       tempMsk.put("Count", "1"); 
                       tempMsk.put("Numbers", block1.get("N").toString());
                    }
                 MskList.put(block1.get("MSK").toString(), tempMsk );
                }
            }
           HashMap block2 = (HashMap)temp.get("Blok2"); 
           if (block2!=null){
                if (block2.containsKey("MSK")){
                    HashMap tempMsk = new HashMap();
                    tempMsk.put("MSK", block2.get("MSK").toString());
                    if (MskList.containsKey(block2.get("MSK").toString())){
                        HashMap tempCount = (HashMap)MskList.get(block2.get("MSK").toString());
                        double count = Double.parseDouble(tempCount.get("Count").toString());
                        count++;
                        tempMsk.put("Count", String.valueOf(count));
                        String Numbers = tempCount.get("Numbers").toString();
                        Numbers = Numbers+ ", "+block2.get("N").toString();
                        tempMsk.put("Numbers", Numbers);
                    }
                    else {
                       tempMsk.put("Count", "1"); 
                       tempMsk.put("Numbers", block2.get("N").toString());
                    }
                      MskList.put(block2.get("MSK").toString(), tempMsk );
                }
              
            }
        }
        //Выводим на печать
        Iterator it1 = MskList.entrySet().iterator();
        int countmsk=2;
        while(it1.hasNext()){
            Map.Entry msk_en= (Map.Entry)it1.next();
            HashMap msk=(HashMap)msk_en.getValue();
            Row row3Data = sheet3.createRow(countmsk);
            cell3 = row3Data.createCell(0);
            cell3.setCellValue(String.valueOf(countmsk-2));
            cell3 = row3Data.createCell(1);
            cell3.setCellValue(msk.get("MSK").toString());
            cell3 = row3Data.createCell(2);
            cell3.setCellValue(msk.get("Count").toString());
            cell3 = row3Data.createCell(3);
            cell3.setCellValue(msk.get("Numbers").toString());  
            countmsk++;
        }
        
        CellRangeAddress mergedCellRange = new CellRangeAddress(0, 0, 0, 27);
        sheet.addMergedRegion(mergedCellRange);
        CellRangeAddress mergedCellRange_1 = new CellRangeAddress(0, 0, 0, 19);
        sheet1.addMergedRegion(mergedCellRange_1);
        CellRangeAddress mergedCellRange_2 = new CellRangeAddress(0, 0, 0, 11);
        sheet2.addMergedRegion(mergedCellRange_2);
        
        Row rowBR = sheet.createRow(1);
        Row rowBR1 = sheet1.createRow(1);
        Row rowBR2 = sheet2.createRow(1);
        
        sheet.createRow(2);
        sheet1.createRow(2); 
        sheet2.createRow(2);
        setCellDataStyleSpektr(sheet,style,style1,7);
        setCellDataStyleSpektr(sheet1,style,style1,5);
        setCellDataStyleSpektr(sheet2,style,style1,3);
        //Цикл по всем блокам 
        for (int i=0; i<4;i++){
          for (int ll = 0; ll<7;ll++){
              Cell cell = rowBR.createCell(ll+i*7);
              cell.setCellStyle(styleHeader);
          }
          for (int ll = 0; ll<5;ll++){
              Cell cell1 = rowBR1.createCell(ll+i*5);
              cell1.setCellStyle(styleHeader);
          }
          for (int ll = 0; ll<3;ll++){
              Cell cell2 = rowBR2.createCell(ll+i*3);
              cell2.setCellStyle(styleHeader);
          }
          rowBR.getCell(i*7).setCellValue("БР-"+String.valueOf(i+1));
          rowBR1.getCell(i*5).setCellValue("БР-"+String.valueOf(i+1));
          rowBR2.getCell(i*3).setCellValue("БР-"+String.valueOf(i+1));
          
          CellRangeAddress mergedCellRange1 = new CellRangeAddress(1, 1, i*7, i*7+6);
          sheet.addMergedRegion(mergedCellRange1);
          
          CellRangeAddress mergedCellRange2 = new CellRangeAddress(1, 1, i*5, i*5+4);
          sheet1.addMergedRegion(mergedCellRange2);
          
          CellRangeAddress mergedCellRange3 = new CellRangeAddress(1, 1, i*3, i*3+2);
          sheet2.addMergedRegion(mergedCellRange3);
   
          setHeaderSpektr(sheet,styleColHeader,7,2,str,i);
          setHeaderSpektr(sheet1,styleColHeader,5,2,str1,i);
          setHeaderSpektr(sheet2,styleColHeader,3,1,str2,i);
          ArrayList BR = (ArrayList)data.getBR(String.valueOf(i+1)); // Получаем список позиций блока
          int pos_count=3;
          // Записываем позиции в файл
          for (Object pos:BR){
              HashMap Block = (HashMap)pos;
              String pos_str = Block.get("Position").toString();
              Row DataRow = sheet.getRow(pos_count);
              Row DataRow1 = sheet1.getRow(pos_count);
              Row DataRow2 = sheet2.getRow(pos_count);
              
              pos_count++;
              if ((boolean)Block.get("Exist")){
                    DataRow.getCell(i*7).setCellValue(pos_str);
                    DataRow1.getCell(i*5).setCellValue(pos_str);
                    DataRow2.getCell(i*3).setCellValue(pos_str);
                    DataRow2.getCell(i*3+2).setCellValue(Block.get("Freq").toString());
              }
              HashMap Block1 =(HashMap)Block.get("Blok1");
              if (Block1!=null){
                 DataRow.getCell(i*7+2).setCellValue(Block1.get("N").toString());
                 String Msk;
                 if (Block1.containsKey("Note")){
                     if (Block1.get("Note")!=null){
                        Msk= Block1.get("MSK").toString() +"  ("+ Block1.get("Note").toString()+")";
                     }
                     else {
                        Msk= Block1.get("MSK").toString(); 
                     }
                 }
                 else {
                     MSK.PSI.Data dat = new MSK.PSI.Data();
                     String note = dat.getMskNote(Block1.get("MSK").toString());
                     if (note==null){
                        Msk= Block1.get("MSK").toString();
                     }
                     else {
                       Msk= Block1.get("MSK").toString() +"  ("+ note+")";  
                     }
                 }
                 DataRow1.getCell(i*5+2).setCellValue(Msk);
                 if (Block1.get("Cn")!=null){
                   DataRow.getCell(i*7+3).setCellValue(Block1.get("Cn").toString());  
                 }
              }
              HashMap Block2 =(HashMap)Block.get("Blok2");
              if (Block2!=null){
                 DataRow.getCell(i*7+5).setCellValue(Block2.get("N").toString());
                 String Msk;
                 if (Block2.containsKey("Note")){
                     if (Block2.get("Note")!=null){
                        Msk= Block2.get("MSK").toString() +"  ("+ Block2.get("Note").toString()+")";
                     }
                     else {
                        Msk= Block2.get("MSK").toString(); 
                     }
                 }
                 else {
                     MSK.PSI.Data dat = new MSK.PSI.Data();
                     String note = dat.getMskNote(Block2.get("MSK").toString());
                     if (note==null){
                        Msk= Block2.get("MSK").toString();
                     }
                     else {
                       Msk= Block2.get("MSK").toString() +"  ("+ note+")";  
                     }
                 }
                 DataRow1.getCell(i*5+4).setCellValue(Msk);
                 if (Block2.get("Cn")!=null){
                   DataRow.getCell(i*7+6).setCellValue(Block2.get("Cn").toString());  
                 }
              }
          }
          
        }
                  
        //Корректируем ширину ячеек  
         for (int l = 0; l<28; l++){
             sheet.setColumnWidth(l, 6*256);
             sheet1.setColumnWidth(l, 8*256);
         }
         sheet.setColumnWidth(0, 4*256);
         sheet.setColumnWidth(7, 4*256);
         sheet.setColumnWidth(14, 4*256);
         sheet.setColumnWidth(21, 4*256);
         sheet.setColumnWidth(1, 4*256);
         sheet.setColumnWidth(8, 4*256);
         sheet.setColumnWidth(15, 4*256);
         sheet.setColumnWidth(22, 4*256);
         sheet.setColumnWidth(3, 4*256);
         sheet.setColumnWidth(10, 4*256);
         sheet.setColumnWidth(20, 4*256);
         sheet.setColumnWidth(6, 4*256);
         sheet.setColumnWidth(13, 4*256);
         sheet.setColumnWidth(17, 4*256);
        try {
            try (FileOutputStream outputStream = new FileOutputStream(fileName)) {
                workbook.write(outputStream);
                workbook.close();
            }
            System.out.println("Data has been written to Excel file successfully.");
        } catch (IOException e) {
        }
        
   } 
}
