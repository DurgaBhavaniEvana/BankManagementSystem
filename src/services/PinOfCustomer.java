package services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import databaseOperations.DatabaseConnection;

public class PinOfCustomer {

	public static int getPin(long accNo) {
		int pin=0;
		try {
    		Connection con = DatabaseConnection.getConnection();
    		String query="select p.pin from customerdetails c inner join customer_login p on c.customerid = p.customerid where c.accountnumber=?";
    		PreparedStatement ps=con.prepareStatement(query);
    		ps.setLong(1, accNo);
    		ResultSet rs = ps.executeQuery();
    		if(rs.next()) 
    			return pin=rs.getInt("pin");
    	}
    	catch(Exception e){
    		e.printStackTrace();
    	}
		return pin;
	}
	public static boolean validPin(int pin) {
		if(pin>99999&&pin<1000000)
			return true;
		return false;
	}
}
