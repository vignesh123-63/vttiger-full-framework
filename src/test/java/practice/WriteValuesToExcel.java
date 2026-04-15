package practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteValuesToExcel {

	public static void main(String[] args) throws IOException {
		FileInputStream fis =new FileInputStream("C:\\Users\\Dell\\Desktop\\src\\testdata.xls.xls");
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh = wb.getSheet("cars");
	Row r = sh.getRow(2);
	Cell c = r.createCell(2);
	c.setCellValue("BMW");
	FileOutputStream fos= new FileOutputStream("C:\\Users\\Dell\\Desktop\\src\\testdata.xls.xls");
	wb.write(fos);	

	}

}
