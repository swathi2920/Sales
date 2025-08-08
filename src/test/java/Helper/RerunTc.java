package Helper;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RerunTc implements IRetryAnalyzer
{
	private int cycle=2;
	private int start=0;
	
	@Override
	public boolean retry(ITestResult result) 
	{
		if(start < cycle)
		{
			System.out.println(start);
			start++;
			return true;
		}
		return false;
	}

}
