package db;
import java.sql.*;

public class DbConnection {
	private static final String url ="jdbc:mysql://localhost:3306/busReservation"; 
	private static final String name="root";
	private static final String pass="root777";
	

		public static Connection getconnection() throws SQLException{
			
			return DriverManager.getConnection(url,name,pass);
			
			
		}

}
