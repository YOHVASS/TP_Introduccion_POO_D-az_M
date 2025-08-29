/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */

import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author admin
 */
public class libroNGTest {
    
    public libroNGTest() {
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
     * Test of getTitulo method, of class libro.
     */
    @Test
    public void testGetTitulo() {
        System.out.println("getTitulo");
        libro instance = new libro();
        String expResult = "";
        String result = instance.getTitulo();
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAutor method, of class libro.
     */
    @Test
    public void testGetAutor() {
        System.out.println("getAutor");
        libro instance = new libro();
        String expResult = "";
        String result = instance.getAutor();
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAnioPublicacion method, of class libro.
     */
    @Test
    public void testGetAnioPublicacion() {
        System.out.println("getAnioPublicacion");
        libro instance = new libro();
        int expResult = 0;
        int result = instance.getAnioPublicacion();
        assertEquals(result, expResult);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
