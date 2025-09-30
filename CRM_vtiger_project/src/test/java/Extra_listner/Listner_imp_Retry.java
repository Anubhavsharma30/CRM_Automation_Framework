package Extra_listner;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
	
	public class Listner_imp_Retry implements IRetryAnalyzer{
		int count = 0;
		int initcount=7;

		@Override
		public boolean retry(ITestResult result) {
			if(count<initcount) {
				count++;
				return true;
			}else {
			// TODO Auto-generated method stub
			return false;
		}
		}
		
	}


