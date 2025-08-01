package com.cts.selenium.t16_excel_poi;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtil {
    public static void readExcelData(String testcaseName){
        try(FileInputStream fis = new FileInputStream("testdata/purchaseapp.testdata.xlsx")){
            Workbook wb = WorkbookFactory.create(fis);
            Sheet s  = wb.getSheetAt(0);
            int rowCount = s.getPhysicalNumberOfRows();
            for(int eachRow=1;eachRow<rowCount;eachRow++){
                Row r = s.getRow(eachRow);
                int cellCount = r.getPhysicalNumberOfCells();
                String tcn = r.getCell(2).getStringCellValue().trim().toLowerCase();
                String tcrunStatus = r.getCell(3).getStringCellValue();
                if(tcn.equalsIgnoreCase(testcaseName.toLowerCase()) && tcrunStatus.equalsIgnoreCase("y")){
                    for(int eachCell=4;eachCell<cellCount;eachCell++){
                        String cellData = r.getCell(eachCell).getStringCellValue();
                        System.out.println(cellData+"\t");
                    }
                    System.out.println();
                }
            }
        }catch(IOException ioe){
            throw new RuntimeException(ioe);
        }
    }
    public static void main(String[] abcdef){
        ExcelUtil.readExcelData("VerifyingHomePageTitle");
    }
}
