package Helper;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import org.testng.IAnnotationTransformer;
import org.testng.annotations.ITestAnnotation;

public class ReRunListener implements IAnnotationTransformer
{
	@Override
   public void transform(ITestAnnotation itest, Class class1 , Constructor const1,Method method1)
   {
	   itest.setRetryAnalyzer(Helper.RerunTc.class);
	  
   }
}
