package dao;

import java.sql.*;

import db.DbConnection;

import model.Booking;

public class BusDao {
	
	
		public void BusView(Booking book) throws SQLException{
			
			java.sql.Date date=java.sql.Date.valueOf(book.ldate);
			String query="{call bus_view(?)}";
			Connection con=DbConnection.getconnection();
			CallableStatement cst=con.prepareCall(query);
			
			cst.setDate(1, date);
			
			ResultSet rs=cst.executeQuery();
			
	
			
			while(rs.next()) {
				
				System.out.println("bus number is '"+ rs.getInt(1)+"'  Bus type '"+ rs.getString(2)+"' bus name '"+ rs.getString(3) +"'  capacity is '" + rs.getInt(4) +"' date '"+ date+ "' available seats '"+ rs.getInt(5) +"' \n" );
			}
			
		}
		
		public boolean checkBusNo(Booking book) throws SQLException {
			
			String query="select exists(select 1 from bus where bus_num =" + book.busnum+ ") from bus;";
			Connection con=DbConnection.getconnection();
			Statement st=con.createStatement();
			ResultSet rs=st.executeQuery(query);
			
			rs.next();
			
			return( rs.getInt(1)==1) ?true: false;
			
			
			
		}
		
		
		
		public int getCapacity (Booking book)throws SQLException{
			
			String query="select  capacity  from bus where ? = bus_num";
			Connection con =DbConnection.getconnection();
			PreparedStatement pst=con.prepareStatement(query);
			pst.setInt(1, book.busnum);
			
			ResultSet rs=pst.executeQuery();
			rs.next();
			
			return rs.getInt(1);
			
		}
		
		public int availability (Booking book) throws SQLException{
			
			String query="{ ?=call available_seats(?,?)}";
			Connection con =DbConnection.getconnection();
			CallableStatement cst=con.prepareCall(query);
			cst.registerOutParameter(1,Types.INTEGER);
			cst.setInt(2, book.busnum );
			java.sql.Date d=java.sql.Date.valueOf(book.ldate);
			cst.setDate(3, d);
			cst.execute();
			
			return cst.getInt(1);
			
		}
	
}
