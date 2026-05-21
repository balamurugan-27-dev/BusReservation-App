package model;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Booking {
	public String pname;
	public int busnum;
	public  String date;
	public LocalDate  ldate;
	
	public Booking()
	{
		Scanner sc= new Scanner(System.in);
		System.out.println(" Enter your name  ");
		pname=sc.next();
		
		while(true) {
		
			try {
			System.out.println(" Enter your Bus number");
			busnum=sc.nextInt();
			break;
			
			}
			
			catch(InputMismatchException e) {
				System.out.println("please enter number only in Bus number");
				sc.next();
			}
		
		}
		
		while(true) {
			
			try {
			System.out.println("Enter you travel date in dd/MM/yyyy");
			date=sc.next();
			
			DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDate travel=LocalDate.parse(date,f);
			LocalDate today=LocalDate.now();
			
			if(travel.isAfter(today)|| travel.isEqual(today)) {
		      ldate=travel;
		      break;
		      
				}
			else {
				System.out.println("please enter today or future day");
			}
			
			}
			
			catch(DateTimeParseException e) {
				System.out.println("enter valid date and in this format dd/MM/yyyy ");
				
				
			}
		
		}
		sc.close();
	}
	
	

}
