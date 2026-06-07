   package Utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

    public static Object[][] getTestData(
            String filePath,
            String sheetname)
            throws IOException {

        // Read Excel File
        FileInputStream fis =
                new FileInputStream(filePath);

        // Workbook
        XSSFWorkbook workbook =
                new XSSFWorkbook(fis);

        // Sheet
        XSSFSheet sheet =
                workbook.getSheet(sheetname);

        // Row Count
        int rows =
                sheet.getLastRowNum();

        // Column Count
        int cols =
                sheet.getRow(0).getLastCellNum();

        // Object Array
        Object[][] data =
                new Object[rows][cols];

        // Formatter
        DataFormatter formatter =
                new DataFormatter();

        // Read Data
        for(int i=1; i<=rows; i++) {

            for(int j=0; j<cols; j++) {

                data[i-1][j] =
                        formatter.formatCellValue(
                                sheet.getRow(i)
                                     .getCell(j));
            }
        }

        workbook.close();

        fis.close();

        return data;
    }
}