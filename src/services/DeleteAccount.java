package services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import databaseOperations.DatabaseConnection;

public class DeleteAccount {

	public static void deleteAccount(long accNo) {
		    	try {
		    		Connection con = DatabaseConnection.getConnection();
		    		String query="delete from customerdetails where accountnumber=?";
		    		PreparedStatement ps=con.prepareStatement(query);
		    		ps.setLong(1, accNo);
		    		int rows=ps.executeUpdate();
		    		if(rows>=1) 
		    			System.out.println("Customer with account number "+accNo+" deleted successfully.\n");
		    		else 
		    			System.out.println("Check the account number.\n");
		    	}
		    	catch(Exception e){
		    		e.printStackTrace();
		    	}
	}
}
