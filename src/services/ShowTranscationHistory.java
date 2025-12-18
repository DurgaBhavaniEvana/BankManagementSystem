package services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import databaseOperations.DatabaseConnection;

public class ShowTranscationHistory {

	public static void showTranscationHistory(long accNo) {
		boolean found=false;
		//transcations history
			try {
				Connection con = DatabaseConnection.getConnection();
				String query = "select amount,type,date from transactions where accountnumber=?";
				PreparedStatement ps = con.prepareStatement(query);
			    ps.setLong(1, accNo);
			    ResultSet rs = ps.executeQuery();
			    while(rs.next()) {
					found=true;
					System.out.println("Amount:"+rs.getDouble("amount")+" Type:"+rs.getString("type")+" Date:"+rs.getString("date"));
				}
			    
			}
			catch (Exception e) {
	            e.printStackTrace();
	        }
			//transfer history
				try {
					Connection con = DatabaseConnection.getConnection();
					String query = "select receiver_account,amount,transfer_date,status from transfers where sender_account=?";
					PreparedStatement ps1 = con.prepareStatement(query);
				    ps1.setLong(1, accNo);
				    ResultSet rs1 = ps1.executeQuery();
				    while(rs1.next()) {
						found=true;
						System.out.println("Account No of receiver :"+rs1.getLong("receiver_account")+"Amount:"+rs1.getDouble("amount")+" Date:"+rs1.getString("transfer_date")+" Type:"+rs1.getString("status"));
					}
				}
				catch (Exception e) {
		            e.printStackTrace();
		        }
			if(!found)
		        System.out.println("No transactions history.\n");
	}
}
