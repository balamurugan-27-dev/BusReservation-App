package main;
import dao.*;
import model.Booking;



import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
	
		try {
			
			Scanner sc=new Scanner(System.in);
			
			while(true) {
				int i=0;
				
			
				System.out.println("To Book Ticket press 1 OR  TO exit press 2");
				i= sc.nextInt();
				
				if(i==2) {
					break;
				}
				if(i!=1) {
					System.out.println("enter only 1 or 2");
					continue;
				}
				
				BusDao busdao=new BusDao();
				Booking book=new Booking();
				BookingDao bdao=new BookingDao();
				
				
				
				
		
				
				if(busdao.checkBusNo(book)){
					
					if(busdao.availability(book)>0) {
						
						bdao.addBooking(book);
						
					}
					
					else {
						System.out.println("'Booking canceled'  this bus is full sorry for this inconvenience please try other bus  \n  ");
						busdao.BusView(book);
					
					}
					
					
				}
				
				else {
					System.out.println("this bus number "+ book.busnum+" is not availabe  please try availabe bus \n ");
					busdao.BusView(book);
				}
				
			}
			
			
			
			while(true) {
				
				System.out.println("to view booking list press '1' exit press '2'");
				
				int i=sc.nextInt();
				
				
				
				if(i==2) {
					
					break;
				}
				
				if(i!=1) {
					
					System.out.println("enter only 1 or 2");
					continue;
				}
				
				
				
				BookingDao.viewBooking();
			
			
			}
		
			sc.close();
		}
		
		
		catch (Exception e) {
			e.printStackTrace();
			
			System.out.println(" error occured");
	
		}
		
		
	}

}
