package validations;

import org.testng.ITestResult;
import org.testng.asserts.SoftAssert;

public class Assertions {

    SoftAssert soft = new SoftAssert();

    public void assertEqualsString(String actual, String expected, String message)
    {
        soft.assertEquals(actual,expected,message);
    }

    public void assertEqualsInt(int actual,int expected,String message)
    {
        soft.assertEquals(actual,expected,message);
    }

    public void assertNotEquals(String actual,String expected,String message)
    {
        soft.assertNotEquals(actual,expected,message);
    }

    public void assertTrueString(String actual, String expected, String message)
    {
        soft.assertTrue(actual.contains(expected),message);
    }

    public void assertTrueBoolean(boolean condition,String message){
        soft.assertTrue(condition,message);
    }

    public void assertFalse(String actual,String expected,String message)
    {
        soft.assertFalse(actual.contains(expected),message);
    }

    public void assertFail(String message)
    {
        soft.fail(message);
    }

    public void assertAll(){
        soft.assertAll();
    }

    public void getClassAndMethodNames(ITestResult result){
        String className = result.getTestClass().getName();
        String methodName = result.getMethod().getMethodName();
    }
}
