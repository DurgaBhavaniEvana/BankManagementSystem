package services;

import java.util.Scanner;

public class UserInterface {
    static Scanner sc=new Scanner(System.in);
    public static void userInterface() {
	boolean val=true;
	while(val) {
	System.out.println("Enter a option\n1.Show Balance\n2.Deposit Money\n3.Withdraw Money\n4.Transfer money\n5.Show Transcation History\n6.Update Mobile Number\n7.Delete Account\n8.LogOut");	
	int option=sc.nextInt();
	switch(option) {
	case 1:{
		System.out.println("Enter your account number:");
		long accNo=sc.nextLong();
		System.out.println("Enter a pin:");
		int pin=sc.nextInt();
		if(PinOfCustomer.getPin(accNo)==pin) {
		double balance=PeformingTranscations.getBalance(accNo);
		if(balance>-1) {
			System.out.println("Account Balance of account number "+accNo+" is "+balance+"\n");
		}
		}
		else
			System.out.println("Invalid pin!!!");
	}break;
    case 2:{
    	PeformingTranscations.deposit();
	}break;
    case 3:{
    	PeformingTranscations.withdraw();
	}break;
    case 4:{
    	PeformingTranscations.transferMoneyToOthers();
	}break;
    case 5:{
    	System.out.println("Enter your account number:");
		long accNo=sc.nextLong();
		System.out.println("Enter a pin:");
		int pin=sc.nextInt();
		if(PinOfCustomer.getPin(accNo)==pin) 
		ShowTranscationHistory.showTranscationHistory(accNo);
		else
			   System.out.println("Invalid AccountNo or Pin!!!");
	}break;
    case 6:{
    	System.out.println("Enter your account number:");
		long accNo=sc.nextLong();
		System.out.println("Enter a pin:");
		int pin=sc.nextInt();
		if(PinOfCustomer.getPin(accNo)==pin) 
		UpdateDetails.updateMobileNumber(accNo);
		else
			   System.out.println("Invalid AccountNo or Pin!!!");
    }break;
    case 7:{
    	System.out.println("Enter your account number:");
		long accNo=sc.nextLong();
		System.out.println("Enter a pin:");
		int pin=sc.nextInt();
		if(PinOfCustomer.getPin(accNo)==pin) {
		DeleteAccount.deleteAccount(accNo);
		val=false;
		}
		else
			   System.out.println("Invalid AccountNo or Pin!!!");
	}break;
    case 8:{
    	System.out.println("Successfully Logout.");
		val=false;
	}break;
	default:System.out.println("Invalid Option.");
	}
	}
	}

}
