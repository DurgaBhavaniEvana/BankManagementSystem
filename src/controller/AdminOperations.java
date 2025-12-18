package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import databaseOperations.DatabaseConnection;

public class AdminOperations {
 static Scanner sc=new Scanner(System.in);
	public static double showBalanceOfBank() {
		try {
			Connection con = DatabaseConnection.getConnection();
			String query = "select sum(balance) as balance from customerdetails";
			PreparedStatement ps = con.prepareStatement(query);
		    ResultSet rs = ps.executeQuery();
		   if(rs.next())
			   return rs.getDouble("balance");
		}
		catch (Exception e) {
            e.printStackTrace();
        }
		return 0;
	}
	public static void showAllUserDeatils() {
		try {
			Connection con = DatabaseConnection.getConnection();
			String query = "select * from customerdetails";
			PreparedStatement ps = con.prepareStatement(query);
		    ResultSet rs = ps.executeQuery();
		    System.out.println("Customer Details are shown below:\n");
		   while(rs.next())
			   System.out.println("Customer id:"+rs.getInt("customerid")+" | Customer name:"+rs.getString("customername")+" | Account number:"+rs.getLong("accountnumber")+" | Mobile number:"+rs.getLong("mobilenumber")+" | Email id:"+rs.getString("emailid")+" | Balance:"+rs.getDouble("balance")+" | Date of birth:"+rs.getString("dob")+" | Address"+rs.getString("address")+" | Account Creation Date:"+rs.getTimestamp("accountcreateddate")+"\n");
		}
		catch (Exception e) {
            e.printStackTrace();
        }
	}
	public static void showAllTranscationHistory() {
		boolean found=false;
		//transcations history
			try {
				Connection con = DatabaseConnection.getConnection();
				String query = "select * from transactions";
				PreparedStatement ps = con.prepareStatement(query);
			    ResultSet rs = ps.executeQuery();
			    while(rs.next()) {
					found=true;
					System.out.println("Transcation Id:"+rs.getInt("transaction_id")+" | Account number:"+rs.getLong("accountnumber")+" | Amount:"+rs.getDouble("amount")+" | Type:"+rs.getString("type")+" | Date:"+rs.getString("date")+"\n");
				}
			    
			}
			catch (Exception e) {
	            e.printStackTrace();
	        }
			//transfer history
				try {
					Connection con = DatabaseConnection.getConnection();
					String query = "select * from transfers";
					PreparedStatement ps1 = con.prepareStatement(query);
				    ResultSet rs1 = ps1.executeQuery();
				    while(rs1.next()) {
						found=true;
						System.out.println("Account number:"+rs1.getLong("sender_account")+" | Account No of receiver :"+rs1.getLong("receiver_account")+" | Amount:"+rs1.getDouble("amount")+" | Date:"+rs1.getString("transfer_date")+" | Type:"+rs1.getString("status")+"\n");
					}
				}
				catch (Exception e) {
		            e.printStackTrace();
		        }
			if(!found)
		        System.out.println("No transactions history.\n");
	}
	public static void showBalancesOfAllUsers() {
		try {
			Connection con = DatabaseConnection.getConnection();
			String query = "select customername,accountnumber,balance from customerdetails";
			PreparedStatement ps = con.prepareStatement(query);
		    ResultSet rs = ps.executeQuery();
		   while(rs.next())
			   System.out.println("Customer name:"+rs.getString("customername")+" | Account number:"+rs.getLong("accountnumber")+" | Balance:"+rs.getDouble("balance")+"\n"); 
			   
		}
		catch (Exception e) {
            e.printStackTrace();
        }
	}
	public static void showDetailsByAccountNumber() {
		System.out.println("Enter your account number:");
		long accNo=sc.nextLong();
		try {
			Connection con = DatabaseConnection.getConnection();
			String query = "select * from customerdetails where accountnumber=?";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setLong(1, accNo);
		    ResultSet rs = ps.executeQuery();
		   if(rs.next())
			   System.out.println("Customer id:"+rs.getInt("customerid")+" | Customer name:"+rs.getString("customername")+" | Account number:"+rs.getLong("accountnumber")+" | Mobile number:"+rs.getLong("mobilenumber")+" | Email id:"+rs.getString("emailid")+" | Balance:"+rs.getDouble("balance")+" | Date of birth:"+rs.getString("dob")+" | Address"+rs.getString("address")+" | Account Creation Date:"+rs.getTimestamp("accountcreateddate")+"\n");
		   else
			   System.out.println("Invalid account number...");
		}
		catch (Exception e) {
            e.printStackTrace();
        }
	}
}
