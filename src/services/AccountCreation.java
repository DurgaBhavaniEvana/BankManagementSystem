package services;

import java.sql.Connection;
import java.util.Scanner;
import databaseOperations.DatabaseConnection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountCreation {
	static Scanner sc=new Scanner(System.in);
	static Connection con = DatabaseConnection.getConnection();
    static boolean isValidateData=true;
	private String cName;
	private long cMobileNo;
	private String cEmailId;
	private String cDob;
	private String cAddress;
	
	public static boolean createAccount() {
		System.out.println("Enter customer name(Note:Name is mandatory)");
		String name=sc.nextLine();
		System.out.println("Enter mobile no(Note:Mobile number is mandatory)");
		long mobileNo=sc.nextLong();
		System.out.println("Enter Email Id(Note:Enter NA if not applicable)");
		String emailId=sc.next();
		System.out.println("Enter your dob in yyyy-mm-dd format(Note:Enter NA if not applicable)");
		String dob=sc.next();
		System.out.println("Enter address(Note:Enter NA if not applicable)");
		String address=sc.nextLine();
		sc.next();
		AccountCreation account=new AccountCreation(name,mobileNo,emailId,dob,address);
		if(isValidateData) {
			try {
				String query = "INSERT INTO customerdetails(customername, mobilenumber, emailid, dob, address) VALUES (?, ?, ?, ?, ?)";
		        PreparedStatement ps = con.prepareStatement(query);
		        ps.setString(1, name);
		        ps.setLong(2, mobileNo);
		        if (emailId.equalsIgnoreCase("NA") || emailId.isEmpty())
		            ps.setNull(3, java.sql.Types.VARCHAR);
		        else
		            ps.setString(3, emailId);
		        if (dob.equalsIgnoreCase("NA") || dob.isEmpty())
		            ps.setNull(4, java.sql.Types.DATE);
		        else
		            ps.setDate(4, java.sql.Date.valueOf(dob));
		        if (address.equalsIgnoreCase("NA") || address.isEmpty())
		            ps.setNull(5, java.sql.Types.VARCHAR);
		        else
		            ps.setString(5, address);
		        int rows = ps.executeUpdate();
		        if(rows>0) {
		        	System.out.println("\nCongratulations! " + name + " account has been created successfully.");
		        	String query1="select accountnumber,customerid from customerdetails where mobilenumber="+mobileNo;
		        	 PreparedStatement ps1 = con.prepareStatement(query1);
		        	 ResultSet rs=ps1.executeQuery();
		        	 long accNo=0;
		        	 int customerId=0;
		     		if(rs.next()) {
		     			accNo=rs.getLong("accountnumber");
		     			customerId=rs.getInt("customerid");
		     		}
		     		System.out.println("With Account No:"+accNo);
		        	if(!createUserNameAndPassword(customerId))
		        		return false;
		        }
		        else
		        	System.out.println("Account creation failed");
				}
		        catch (Exception e) {
		            e.printStackTrace();
		        }
		}
		return isValidateData;
	}
	public AccountCreation(String name,long mobileNo,String emailId,String dob,String address) {
		setName(name);
		setMobileNo(mobileNo);
		setEmailId(emailId);
		setDOB(dob);
		setAddress(address);
	}
	
	//validation method for name
	public boolean validateName(String name) {
		if(name.matches(".*\\d.*"))
			return false;
		return true;
	}
	//setter method for name
	public void setName(String name) {
		if(validateName(name))
			cName=name;
		else {
			System.out.println("Invalid name.");
			isValidateData=false;
		}
	}
	//getter method for name
	
	public String getName() {
		return cName;
	}
	
	//validation method for mobile no
	public boolean validateMobileNo(long mobileNo) {
		String phoneNo=mobileNo+"";
		if(phoneNo.length()==10) {
			char firstDigit=phoneNo.charAt(0);
			if(firstDigit=='9'||firstDigit=='8'||firstDigit=='7'||firstDigit=='6')
				return true;
			return false;
		}
			return false;
	}
	//setter method for mobile no
	public void setMobileNo(long mobileNo) {
		if(validateMobileNo(mobileNo))
			cMobileNo=mobileNo;
		else {
			System.out.println("Invalid MobileNo");
			isValidateData=false;
		}
	}
	//getter method for mobile no
	public long getMobileNo() {
		return cMobileNo;
	}
	//validation method for email id
	public boolean validateEmailId(String emailId) {
		if(emailId.endsWith("@gmail.com")) {
			char firstLetter=emailId.charAt(0);
			if(firstLetter>='a'&&firstLetter<='z')
				return true;
			return false;
		}
		return false;
	}
	//setter method for email id
	public void setEmailId(String emailId) {
		if(validateEmailId(emailId)||emailId.equalsIgnoreCase("na"))
			cEmailId=emailId;
		else {
			System.out.println("Invalid EmailId");
			isValidateData=false;
		}
	}
	//getter method for email id
	public String getEmailId() {
		return cEmailId;
	}
	//validation method for dob
	public boolean validateDOB(String dob) {
		int count=0;
		if(dob.length()==10) {
		for(int i=0;i<dob.length();i++) {
			if(i==4||i==7) {
				if(dob.charAt(i)=='-')
				count++;
			}
			else {
				if(Character.isDigit(dob.charAt(i)))
					count++;
			}
		}
		}
		if(count==10)
			return true;
		return false;
	}
	//setter method for dob
	public void setDOB(String dob) {
		if(validateDOB(dob)||dob.equalsIgnoreCase("na"))
			cDob=dob;
		else {
			System.out.println("Invalid Date of birth.");
			isValidateData=false;
		}
	}
	//getter method for dob
	public String getDOB() {
		return cDob;
	}
	//validation method for address
	//setter method for address
	public void setAddress(String address) {
		cAddress=address;
	}
	//getter method for address
	public String getAddress() {
		return cAddress;
	}
	//validation method for password
	public static boolean  validatePassword(String password) {
		int countUpperChar=0;int countLowerChar=0;
		int countDigitsChar=0;int countSpecialChar=0;
		if(password.length()>=8&&password.length()<=16) {
			for(int i=0;i<password.length();i++) {
				char ch=password.charAt(i);
				if(ch>='A'&&ch<='Z')
					countUpperChar++;
				else if(ch>='a'&&ch<='z')
					countLowerChar++;
				else if(ch>='0'&&ch<='9')
					countDigitsChar++;
				else
					countSpecialChar++;
			}
			if(countUpperChar==0||countLowerChar==0||countDigitsChar==0||countSpecialChar==0)
				return false;
			else
				return true;
		}
		else
			return false;
	}
	//method for taking username and password from user
	public static boolean createUserNameAndPassword(int customerId) {
		System.out.println("\nCreate your login credentials here:");
		System.out.println("Create username:");
		String userName=sc.next();
		System.out.println("Create Password:");
		String password=sc.next();
		System.out.println("Create pin:\n(Note:Must me 6 digits)");
		int pin=sc.nextInt();
		if(PinOfCustomer.validPin(pin)&&validatePassword(password)) {
		try {
			String query = "insert into customer_login(customerid, username, password,pin) VALUES (?,?,?,?)";
	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setInt(1, customerId);
	        ps.setString(2, userName);
	        ps.setString(3, password);
	        ps.setInt(4, pin);
	        int rows = ps.executeUpdate();
	        if(rows>0) 
	        	System.out.println("Succefully your login credentials created and Logged into your account.\n");
	        else
	        	System.out.println("Login credentials creation failed.\n");
		}
		catch (Exception e) {
            e.printStackTrace();
        }
		return true;
		}
		else {
			System.out.println("Invalid pin or password!!!");
			return false;
		}
	}
}
