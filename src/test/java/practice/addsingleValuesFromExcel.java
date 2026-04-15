package practice;

import java.io.FileInputStream;

import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class addsingleValuesFromExcel {

	public static void main(String[] args) throws IOException {
	
		FileInputStream fis= new FileInputStream("C:\\Users\\t.vignesh\\Desktop\\src\\testdata.xls.xls");
		Workbook wb= WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("vignesh");
		DataFormatter df = new DataFormatter();
		Row r=sh.getRow(0);
		for(int i=0;i<r.getLastCellNum();i++) {
			Cell c = r.getCell(i);
			String Value =df.formatCellValue(c);
			System.out.println(Value+"   "); 
			
		}
		
		
		
		
		
		
	}

}
