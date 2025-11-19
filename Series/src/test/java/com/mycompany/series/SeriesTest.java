/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.series;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Manana
 */
public class SeriesTest {
    
    public SeriesTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of main method, of class Series.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Series.main(args);
       
    }

    /**
     * Test of startApplication method, of class Series.
     */
    @Test
    public void testStartApplication() {
        System.out.println("startApplication");
        Series instance = new Series();
        instance.startApplication();
       
    }

    /**
     * Test of CaptureSeries method, of class Series.
     */
    @Test
    public void testCaptureSeries() {
        System.out.println("CaptureSeries");
        Series instance = new Series();
        instance.CaptureSeries();
      
       
    }

    /**
     * Test of SearchSeries method, of class Series.
     */
    @Test
    public void testSearchSeries() {
        System.out.println("SearchSeries");
        Series instance = new Series();
        instance.SearchSeries();
       
    }

    /**
     * Test of UpdateSeries method, of class Series.
     */
    @Test
    public void testUpdateSeries() {
        System.out.println("UpdateSeries");
        Series instance = new Series();
        instance.UpdateSeries();
        
    }

    /**
     * Test of DeleteSeries method, of class Series.
     */
    @Test
    public void testDeleteSeries() {
        System.out.println("DeleteSeries");
        Series instance = new Series();
        instance.DeleteSeries();
        
    }

    /**
     * Test of SeriesReport method, of class Series.
     */
    @Test
    public void testSeriesReport() {
        System.out.println("SeriesReport");
        Series instance = new Series();
        instance.SeriesReport();
      
    }

    /**
     * Test of ExitSeriesApplication method, of class Series.
     */
    @Test
    public void testExitSeriesApplication() {
        System.out.println("ExitSeriesApplication");
        Series instance = new Series();
        instance.ExitSeriesApplication();
       
    }
    
}
