package com.ashwini.los.tests;

import com.ashwini.los.pages.LoginPage;
import com.ashwini.los.pages.LoanPage;
import com.ashwini.los.utils.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.*;

public class LoanApplicationTest {
    @BeforeMethod
    public void setUp() { DriverFactory.initDriver(); }
@Test(description="Login to ParaBank and apply for loan")
    public void testLoanApplication() {
        LoginPage lp = new LoginPage(DriverFactory.getDriver());
        lp.navigate();
        lp.login("john", "demo");

        LoanPage loan = new LoanPage(DriverFactory.getDriver());
        loan.navigate();
        loan.applyForLoan("10000", "2000");

        String status = loan.getLoanStatus();
        Assert.assertTrue(status.equals("Approved") || status.equals("Denied"),
            "Status should be Approved or Denied, was: " + status);
    }

    @AfterMethod
    public void tearDown() { DriverFactory.quitDriver(); }
}

