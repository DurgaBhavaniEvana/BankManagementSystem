package controller;

import java.util.Scanner;

import services.DeleteAccount;
import services.PeformingTranscations;
import services.ShowTranscationHistory;

public class AdminInterface {
    static Scanner sc=new Scanner(System.in);
	public static void adminInterface() {
		boolean val=true;
		while(val) {
			System.out.println("       Admin Menu\n1.Show Balance of bank\n2.Show all users details\n3.Show all transactions details\n4.Show balances of all users\n5.Get user detail by account number\n6.Get user amount by account number\n7.Get user transaction details by account number\n8.Delete User account\n9.Logout\nEnter a choice");
			int option=sc.nextInt();
			switch(option) {
			case 1:{
				double amountOfBank=AdminOperations.showBalanceOfBank();
				System.out.println("Amount in the bank:"+amountOfBank+"\n");
			}break;
            case 2:{
            	AdminOperations.showAllUserDeatils();
			}break;
            case 3:{
            	AdminOperations.showAllTranscationHistory();
			}break;
            case 4:{
            	AdminOperations.showBalancesOfAllUsers();
			}break;
            case 5:{
            	AdminOperations.showDetailsByAccountNumber();
			}break;
            case 6:{
            	System.out.println("Enter your account number:");
        		long accNo=sc.nextLong();
        		double balance=PeformingTranscations.getBalance(accNo);
        		if(balance>-1) {
        			System.out.println("Account Balance of account number "+accNo+" is "+balance+"\n");
        		}
			}break;
            case 7:{
            	System.out.println("Enter your account number:");
        		long accNo=sc.nextLong();
        		ShowTranscationHistory.showTranscationHistory(accNo);
			}break;
            case 8:{
            	System.out.println("Enter your account number:");
        		long accNo=sc.nextLong();
        		DeleteAccount.deleteAccount(accNo);
			}break;
            case 9:{
	              val=false;
	              System.out.println("Log out successfully.");
            }break;
            default:System.out.println("Invalid option!");
			}
		}
	}
}
