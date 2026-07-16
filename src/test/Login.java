package test;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Login {

	
	
	@Parameters({"URL","APIKEY"})
	@Test
	
	public void userdata(String uname,String key)
	{
		
		
		System.out.println("URLNAME:" + uname);
		System.out.println("KEYPAIR:" +key);
	}
	
	
}
