package services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import databaseOperations.DatabaseConnection;

public class PeformingTranscations {
	static Scanner sc=new Scanner(System.in);
	
	//get the account balance
	
	public static double getBalance(long accNo) {
		try {
			Connection con = DatabaseConnection.getConnection();
			String query = "SELECT balance FROM customerdetails where accountnumber=?";
			PreparedStatement ps = con.prepareStatement(query);
		    ps.setLong(1, accNo);
		    ResultSet rs = ps.executeQuery();
	        if(rs.next()) {
	        	return rs.getDouble("balance");
	        }
	        else
	        	System.out.println("Invalid account number.Try again!!!\n");
		}
		catch (Exception e) {
            e.printStackTrace();
        }
       return -1;
	}
	
	//deposit money
	
	public static void deposit() {
		System.out.println("Enter your account number:");
		long accNo=sc.nextLong();
		System.out.println("Enter a pin:");
		int pin=sc.nextInt();
		System.out.println("Enter a deposit money:");
		double money=sc.nextInt();
		if(PinOfCustomer.getPin(accNo)==pin) {
		if(money>0) {
		double balance=getBalance(accNo);
		if(balance>-1) {
			balance+=money;
		if(updateBalance(accNo,balance)) {
			storeTransactionsDetails(accNo,money,"Deposit");
			System.out.println("Successfully deposit "+money+" in "+accNo+"\n");
			}
			else
			  System.out.println("Invalid account number.Try again!!!\n");
			}
		}
		else
			System.out.println("Balance must be greater than 0.\n");
	}
		else
			   System.out.println("Invalid AccountNo or Pin!!!");
	}
	
	//withdraw money
	
	public static void withdraw() {
		System.out.println("Enter your account number:");
		long accNo=sc.nextLong();
		System.out.println("Enter a pin:");
		int pin=sc.nextInt();
		System.out.println("Enter a withdraw money:");
		double money=sc.nextInt();
		double balance=getBalance(accNo);
		if(PinOfCustomer.getPin(accNo)==pin) {
		if(money>0&&money<=balance) {
		if(balance>-1) {
			balance-=money;
		if(updateBalance(accNo,balance)) {
		storeTransactionsDetails(accNo,money,"Withdraw");
		System.out.println("Successfully withdraw "+money+" from "+accNo+"\n");
		}
		else
		  System.out.println("Invalid account number.Try again!!!\n");
		}
		}
		else
			System.out.println("Enter valid balance....\n");
		}
		else
			   System.out.println("Invalid AccountNo or Pin!!!");
	}
	
	//update the balance
	
	public static boolean updateBalance(long accNo,double balance) {
		try {
			Connection con = DatabaseConnection.getConnection();
			String query = "update customerdetails set balance = ? where accountnumber=?";
			PreparedStatement ps = con.prepareStatement(query);
		    ps.setDouble(1, balance);
		    ps.setLong(2, accNo);
		    int count =ps.executeUpdate();
	        if(count>0) {
	        	return true;
	        }
	        else
	        	return false;
		}
		catch (Exception e) {
            e.printStackTrace();
            return false;
        }
	}
	
	//store transactions into transactions
	
	public static void storeTransactionsDetails(long accNo,double balance,String type) {
		try {
			Connection con = DatabaseConnection.getConnection();
			String query = "insert into transactions(accountnumber,amount,type) values (?,?,?)";
	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setLong(1, accNo);
	        ps.setDouble(2, balance);
	        ps.setString(3, type);
	        int rows=ps.executeUpdate();
		}
		catch (Exception e) {
            e.printStackTrace();
        }
	}
	
	//transfer the money to another account
	
	public static void transferMoneyToOthers() {
		System.out.println("Enter sender account number:");
		long senderAccNo=sc.nextLong();
		System.out.println("Enter receiver account number:");
		long receiverAccNo=sc.nextLong();
		System.out.println("Enter a pin:");
		int pin=sc.nextInt();
		System.out.println("Enter money to transfer:");
		double money=sc.nextDouble();
		double sBalance=getBalance(senderAccNo);
		double rBalance=getBalance(senderAccNo);
		if(PinOfCustomer.getPin(receiverAccNo)==pin) {
		if(money>0&&money<=sBalance) {
			if(updateBalance(senderAccNo,sBalance-money)&&updateBalance(receiverAccNo,rBalance+money)) {
				System.out.println("Successfully transfer "+money+" from "+senderAccNo+" to "+receiverAccNo);
				storeTransfersDetails(senderAccNo,receiverAccNo,money);
				}
				else
				  System.out.println("Invalid account number.Try again!!!");
				}
		else
			System.out.println("Can't transfer the money\n");
	}
	else
		   System.out.println("Invalid AccountNo or Pin!!!");
	}
	
	//store transactions into transfers
	
		public static void storeTransfersDetails(long senderAccNo,long receiverAccNo,double balance) {
			try {
				Connection con = DatabaseConnection.getConnection();
				String query = "insert into transfers(sender_account,receiver_account,amount,status) values (?,?,?,?)";
		        PreparedStatement ps = con.prepareStatement(query);
		        ps.setLong(1, senderAccNo);
		        ps.setLong(2, receiverAccNo);
		        ps.setDouble(3, balance);
		        ps.setString(4, "Completed");
		        int rows=ps.executeUpdate();
			}
			catch (Exception e) {
	            e.printStackTrace();
	        }
		}
		
}
