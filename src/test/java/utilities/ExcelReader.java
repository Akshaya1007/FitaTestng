package utilities;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;

public class ExcelReader {

    public static String getData(int row, int column){

        String value = "";

        try{

            FileInputStream fis = new FileInputStream(
                    System.getProperty("user.dir") + "/testdata/students_data.xlsx"
            );

            Workbook wb = WorkbookFactory.create(fis);

            Sheet sheet = wb.getSheet("Sheet1");

            DataFormatter formatter = new DataFormatter();

            value = formatter.formatCellValue(sheet.getRow(row).getCell(column));

            wb.close();
            fis.close();

        }
        catch(Exception e){
            e.printStackTrace();
        }

        return value;
    }
}
