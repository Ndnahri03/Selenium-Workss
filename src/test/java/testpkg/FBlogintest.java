package testpkg;
  
import org.testng.annotations.Test;

import basepkg.Basecls;
import pagepkg.FBlogin;
import utilities.Excel_utils;

public class FBlogintest extends Basecls {
	
	@Test
	public void datadrivenmthd() {
		FBlogin obj=new FBlogin(driver);
		
		String xl="C:\\Users\\USER\\OneDrive\\Selenium Works\\login.xlsx";
		String sheet="login";
		int rowCount=Excel_utils.getRowCount(xl,sheet);
		
		for(int i=1;i<=rowCount;i++) {
			String UserName=Excel_utils.getCellValString(xl,sheet,i,0);
			System.out.println("username---" +UserName);
			
			String pwd=Excel_utils.getCellValString(xl,sheet,i,1);
			System.out.println("password---" +pwd);
			
			driver.get("https://www.facebook.com/");
			obj.setvalues(UserName,pwd);
			obj.login();
			
			
			String expurl="https://www.facebook.com/";
			String acturl=driver.getCurrentUrl();
			
			if(acturl.equals(expurl)) {
				System.out.println("login failed");
			}
			else {
				System.out.println("login successful");
			}
		}
	}

}
