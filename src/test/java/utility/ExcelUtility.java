package utility;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

	public static void main(String[] args) throws Exception {

		FileInputStream fis = new FileInputStream("Testdata/LoginData.xlsx");

		XSSFWorkbook workbook = new XSSFWorkbook(fis);

		XSSFSheet sheet = workbook.getSheet("Sheet1");

		Row row = sheet.getRow(3);

		Cell cell1 = row.getCell(0);
		Cell cell2 = row.getCell(1);

		String username = cell1.toString();
		String password = cell2.toString();

		System.out.println(username);
		System.out.println(password);

		workbook.close();
		fis.close();
	}
}
