package dao;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import db.DbConnection;
import model.*;

public class BookingDao {

	public static void viewBooking() throws SQLException {
		String query="select * from booking";
		Connection con= DbConnection.getconnection();
		Statement st=con.createStatement();
		ResultSet rs=st.executeQuery(query);
		
		while(rs.next()) {
			java.sql.Date d= rs.getDate(4);
			java.sql.Timestamp ts=rs.getTimestamp(5);
			
			LocalDate ld=d.toLocalDate();
			LocalDateTime ldt=ts.toLocalDateTime();
			
			
			DateTimeFormatter dformat=DateTimeFormatter.ofPattern("dd/MM/yyyy");
			DateTimeFormatter tformat=DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
			
			String date=ld.format(dformat);
			String timeStamp=ldt.format(tformat);
			System.out.println(" Booking id '" + rs.getInt(1)+"' passanger name '"+ rs.getString(2) 
			+ "' bus num '"+ rs.getInt(3)+ "' travel date '"+  date + "' booked time '"+ timeStamp +"' \n");
		}
		
		
	}
	
	
	public void addBooking(Booking book) throws SQLException {
		String query ="insert into booking(passanger_name,bus_num,travel_date,booking_time) values(?,?,?,now())";
		Connection con= DbConnection.getconnection();
		
		PreparedStatement ps=con.prepareStatement(query);
		
		ps.setString(1,book.pname);
		ps.setInt(2,book.busnum);
		
		java.sql.Date sdate=java.sql.Date.valueOf(book.ldate);
		
		ps.setDate(3, sdate);
		
		if(ps.executeUpdate()>0) {
			System.out.println("Booking confirm");
		}
	}
	
	
	public int getBooked(Booking book) throws SQLException{
		
		String query="select count(*)   from booking where bus_num=? and travel_Date=? ";
		Connection con=DbConnection.getconnection();
		PreparedStatement pst=con.prepareStatement(query);
		pst.setInt(1,book.busnum);
		
		java.sql.Date d= java.sql.Date.valueOf(book.ldate);
		pst.setDate(2, d);
		
		ResultSet rs=pst.executeQuery();
		rs.next();
		
		return rs.getInt(1);
		
	}
	

}
