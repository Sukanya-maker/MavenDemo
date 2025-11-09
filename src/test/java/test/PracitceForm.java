package test;


import org.testng.annotations.Test;
import org.testng.Assert;
import base.BaseTest;
import pages.PracticeFormPage;

public class PracitceForm extends BaseTest {
	@Test
    public void fillPracticeFormTest() throws InterruptedException {
		PracticeFormPage formPage = new PracticeFormPage(driver);
        formPage.fillForm();
        
        // Assertion: Verify the success popup title
        String actualTitle = formPage.getPopupTitle();
        String expectedTitle = "Thanks for submitting the form";

        Assert.assertEquals(actualTitle, expectedTitle, "Form submission failed!");
    }

}
