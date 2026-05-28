package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.ProblemUserPage;

public class ProblemUserTest extends BaseTest {

    @DataProvider(name = "problemUserData")
    public Object[][] problemUserData() {
        return new Object[][]{
                {"problem_user", "secret_sauce"}
        };
    }

    @Test(dataProvider = "problemUserData")
    public void loginAsProblemUserTest(String username, String password) {
        ProblemUserPage problemUserPage = new ProblemUserPage(driver, wait, js);
        problemUserPage.loginAsProblemUser();
        Assert.assertTrue(driver.getPageSource().contains("Products"));
    }

    @Test(dataProvider = "problemUserData")
    public void verifyImageIssueTest(String username, String password) {
        ProblemUserPage problemUserPage = new ProblemUserPage(driver, wait, js);
        problemUserPage.loginAsProblemUser();
        Assert.assertTrue(problemUserPage.verifyBrokenImage());
    }

    @Test(dataProvider = "problemUserData")
    public void addProductBehaviorTest(String username, String password) {
        ProblemUserPage problemUserPage = new ProblemUserPage(driver, wait, js);
        problemUserPage.loginAsProblemUser();
        problemUserPage.addProblemProduct();
        Assert.assertEquals(problemUserPage.getProblemBehavior(), "1");
    }

    @Test(dataProvider = "problemUserData")
    public void verifyBrokenBehaviorTest(String username, String password) {
        ProblemUserPage problemUserPage = new ProblemUserPage(driver, wait, js);
        problemUserPage.loginAsProblemUser();
        problemUserPage.addProblemProduct();
        Assert.assertTrue(problemUserPage.getProblemBehavior().contains("1"));
    }
}
