package com.mycompany.chatapplication;
import java.util.*;

public class ChatApplication {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        Login userlogin = new Login();
        
        String username;
        String password;
        String phoneNumber;
        
        // UserName validation
        do {
            System.out.println("Enter your name");
            username = input.nextLine();
            
            if (!userlogin.checkUsername(username)) {
                System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");
            }
            
        } while (!userlogin.checkUsername(username));
        
        System.out.println("Username successfully captured");
        
        // Password validation
        do {
            System.out.println("Enter your password:");
            password = input.nextLine();
            
            if (!userlogin.checkPasswordComplexity(password)) {
                System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character");
            }
        } while (!userlogin.checkPasswordComplexity(password));
        
        System.out.println("Password successfully captured");
        
        // Phone number validation
        do {
            System.out.println("Enter your cellphone number");
            phoneNumber = input.nextLine();
            
            if (!userlogin.checkCellPhoneNumber(phoneNumber)) {
                System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
            }     
        } while (!userlogin.checkCellPhoneNumber(phoneNumber));
        
        System.out.println("Phone number successfully captured");
        
        // Register user 
        String registrationMessage = userlogin.registerUser(username, password);
        System.out.println(registrationMessage);
        
        // This is the login section
        System.out.println("\n=== LOGIN ===");
        
        System.out.println("Enter username: ");
        String loginUsername = input.nextLine();
        
        System.out.println("Enter password: ");
        String loginPassword = input.nextLine();
        
        boolean loginResult = userlogin.loginUser(loginUsername, loginPassword);
        
        // Display login status
        System.out.println(userlogin.returnLoginStatus(loginResult));
        
        input.close();
    }

}
