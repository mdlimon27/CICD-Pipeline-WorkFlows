package com.example;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 * Unit test for simple App.
 */
public class AppTest 
    extends TestCase
{
    /**
     * Create the test case
     *
     * @param testName name of the test case
     */
    public AppTest( String testName )
    {
        super( testName );
    }

    /**
     * @return the suite of tests being tested
     */
    public static Test suite()
    {
        return new TestSuite( AppTest.class );
    }

    /**
     * Rigourous Test :-)
     */
    public void testApp()
    {
        assertTrue( true );
    }
    
    
    /*A sample jUnit test automation script
     * 
     * Created by: Md Shahajada Imran
     * Creation date: 12/28/2026
     * 
     * */ 
    
    public void testName() {
    	String vName="Md Shahajada Imran";
    	String vExpectedName="Md Shahajada Imran";
    	boolean bCheck=vName.equals(vExpectedName); //Checking expected value and actual value are same or not.
    	System.out.println(bCheck);
    	assertTrue(bCheck);
    }
}
