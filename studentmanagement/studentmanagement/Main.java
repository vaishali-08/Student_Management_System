package studentmanagement;

import java.sql.Connection;
import java.sql.DriverManager;

public class Main 
{
	public static void main(String[] args) 
	{
		try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_management",
                "root",
                "12345"
            );

            System.out.println("Database Connected Successfully!");

            con.close();
       
        	        } catch (Exception e) {
        	            System.out.println("Connection Failed!");
        	            e.printStackTrace();
        	        }      
        }
	}

