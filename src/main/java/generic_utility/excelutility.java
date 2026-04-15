package generic_utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class excelutility {

		
	public String getSingleDatafromexcel(String sheetname,int rowindex,int cellindex) throws EncryptedDocumentException, IOException {
		FileInputStream fis= new FileInputStream(ipathutility.excelpath);
		Workbook wb= WorkbookFactory.create(fis);
		Cell c = wb.getSheet(sheetname).getRow(rowindex).getCell(cellindex);
		DataFormatter df = new DataFormatter();
			String value =df.formatCellValue(c);
			return value;
			}
		
	
	
	
	/**
	 * this method is used to fetch multiple data from excel sheet.
	 * @param Sheetname
	 * @param StartrowIndex
	 * @param startcellindex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public List<String> getMultipleDataFromExcel(String Sheetname,int StartrowIndex,int startcellindex ) throws EncryptedDocumentException, IOException {
		FileInputStream fis= new FileInputStream(ipathutility.excelpath);
		Workbook wb= WorkbookFactory.create(fis);
		DataFormatter df = new DataFormatter();
		List<String>a1= new ArrayList<String>();
		Sheet sh = wb.getSheet(Sheetname);
		for(int i =StartrowIndex;i<=sh.getLastRowNum();i++ ) {
			Row r= sh.getRow(i);
			for(int j=startcellindex;j<r.getLastCellNum();j++) {
				Cell c =r.getCell(j);
				String Value = df.formatCellValue(c);
				a1.add(Value);
			}
			
			}
		return a1;
		
	}
	public void writevaluestoexcel(String sheetname,String value,int rowindex,int cellindex) throws EncryptedDocumentException, IOException {
		FileInputStream fis =new FileInputStream(ipathutility.excelpath);
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet(sheetname);
		Row r = sh.getRow(rowindex);
		Cell c = r.createCell(cellindex);
		c.setCellValue(value);
		FileOutputStream fos= new FileOutputStream(ipathutility.excelpath);
		wb.write(fos);	
		
	}
	}


