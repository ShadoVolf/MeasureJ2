/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Export;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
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
}
