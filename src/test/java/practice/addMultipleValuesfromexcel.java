package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import generic_utility.excelutility;

public class addMultipleValuesfromexcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream fis= new FileInputStream("C:\\Users\\Dell\\Desktop\\src\\testdata.xls.xls");
//		Workbook wb= WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("birds");
//		DataFormatter df = new DataFormatter();
//		for(int i =0;i<=sh.getLastRowNum();i++ ) {
//			Row r= sh.getRow(i);
//			for(int j=0;j<r.getLastCellNum();j++) {
//				Cell c =r.getCell(j);
//				String value = df.formatCellValue(c);
//				System.out.println(value+" ");
//			}
//			System.out.println();
//			}
//		
			
	excelutility eutil=new excelutility();
	 List<String> all= eutil.getMultipleDataFromExcel("leads", 1, 0);
	 System.out.println(all);
	
	
		
		}

	}



