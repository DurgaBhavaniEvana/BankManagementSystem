package controller;

import java.util.Scanner;

import services.AccountCreation;
import services.LoginAsCustomer;
import services.UserInterface;

public class MainMenu {
    Scanner sc=new Scanner(System.in);
    
	public void mainMenu() {
		boolean val=true;
		while(val) {
		System.out.println("Enter any below options:\n1.Create Account\n2.Login as customer\n3.Login as admin\n4.Exit");
		int option=sc.nextInt();
		switch(option) {
		case 1:{
			if(AccountCreation.createAccount()) {
			UserInterface.userInterface();
			val=false;
			}
			else
				System.out.println("\nAccount can't create.\n");
		}break;
        case 2:{
        	if(LoginAsCustomer.loginAsCustomer()) {
        		System.out.println("Login successfully...\n");
        		val=false;
        		UserInterface.userInterface();
        	}
        	else{
        		System.out.println("Invalid Credentials\n");
        	};
		}break;
        case 3:{
        	if(AdminLogin.adminLogin()) {
        	System.out.println("Log in successfully!!!\n");
        	AdminInterface.adminInterface();
        	val=false;
        	}
        	else
        	System.out.println("Invalid credensials....\n");
		}break;
        case 4:{
			val=false;
			System.out.println("Thank you for visiting our BANK🙏");
		}break;
		default:{
			System.out.println("Enter valid option.\n");
			System.out.println();
		}
		}
		}
	}
}
