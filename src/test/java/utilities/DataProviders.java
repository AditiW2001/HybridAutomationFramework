package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name ="LoginData")
	public String [][] getData() throws IOException
	{
		String path = ".\\testData\\OpenCart_Login_TestData.xlsx";  //taking xl file from testData

		ExcelUtils xlutils  = new ExcelUtils(path);  //creating an object for ExcelUtils class

		int totalrows = xlutils.getRowCount("Sheet1");
		int totalcols = xlutils.getCellCount("Sheet1", 1);

		String logindata[][] = new String[totalrows][totalcols];  //createed for two dimension array

		for(int i = 1; i<=totalrows;i++) // 1 //read the data from xl storing in 2 dimensional array
		{
			for(int j = 0; j<totalcols ; j++)   //0  i is rows j is col
			{
				logindata[i-1][j]= xlutils.getCellData("Sheet1", i, j);  //1,0    	}
			}
		}
		return logindata; //returning two dimensional array
	}
}