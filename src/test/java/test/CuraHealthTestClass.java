package test;


import java.io.IOException;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.CuraHealthBaseClass;
import page.CuraHealthPageClass;

public class CuraHealthTestClass extends CuraHealthBaseClass {
    private CuraHealthPageClass curaHealthPage;

    @BeforeClass
    @Override
    public void setup() {
        super.setup(); // Initialize WebDriver and navigate to the page
        curaHealthPage = new CuraHealthPageClass(driver); // Initialize the page class
    }

    @Test
    public void testLogin() throws InterruptedException {
        curaHealthPage.login(); // Perform the login action
        // Add assertions here to verify successful navigation to the telemedicine page
    }

    @Test
    public void testSubmitValues() throws Exception {
        curaHealthPage.values(); // Fill in the form and upload the file
    }
    @Test
    public void testconfirm() throws IOException
    {
    	curaHealthPage.confirm();
    }
    @Test
    public void testwindowhandle() throws Exception
    {
    	curaHealthPage.windowhandle();
    }

   





}
