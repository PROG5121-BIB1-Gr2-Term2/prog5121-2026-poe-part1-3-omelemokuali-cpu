/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapplication;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

/**
 *
 * @author Lenovo ThinkPAD
 */
public class LoginTest {
    
    public LoginTest() {  
    }
    
    Login login = new Login();
    
@Test 
    public void testCheckUserName_Valid() {
        assertEquals(true, login.checkUsername("kyl_1"));     
    }
    
    //The username is incorrectly formatted
    @Test
    public void testCheckUserName_Invalid() {
        assertEquals(false, login.checkUsername("kyle!!!!!"));
    }
    
    //The username is missing an underscore
    @Test
    public void testCheckUserName_NoUnderscore() {
        assertEquals(false, login.checkUsername("kyle1"));
    }
    
    //The password meets complexity
    @Test
    public void testCheckPasswordComplexity_Valid() {
        assertEquals(true, login.checkPasswordComplexity("Ch&&sec@ke99"));
    }
    
    //The password does not meet complexity 
    @Test
    public void testCheckPasswordComplexity_Invalid() {
        assertEquals(false, login.checkPasswordComplexity("password"));
    }
    //The cellphone number is incorrectly formatted (Matches your boolean logic)
    @Test
    public void testCheckCellPhoneCorrectlyFormatted() {
        // Matches: Starts with +, digits only, length 10 (excluding +)
        assertTrue(login.checkCellPhoneNumber("+27838968976"));
    }
    
    //The cellphone number is incorrectly formatted
    @Test
    public void testCheckCellPhoneNumberIncorrectlyFormatted() {
        assertFalse(login.checkCellPhoneNumber("0831234567"));
    }
     
    }
     
