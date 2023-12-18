/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package measurej2.Config;

import ConfigUtils.ReadConfig;
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author dima
 */
public class Config_TemplateNGTest {
    
    public Config_TemplateNGTest() {
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
    }

    @BeforeMethod
    public void setUpMethod() throws Exception {
    }

    @AfterMethod
    public void tearDownMethod() throws Exception {
    }

    /**
     * Test of CreateConfig method, of class Config_Template.
     */
    @Test
    public void testCreateConfig() {
        System.out.println("Test CreateConfig");
        Config_Template.CreateConfig();
        boolean result=ReadConfig.TestConfig("21", "Measure", "");
        assertEquals(result,true);
       
    }
    
}
