package com.myproject.programs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class Main {
	private static final String dburl="jdbc:mysql://localhost:3306/hotel_db?user=root&password=Mahesh@23";
	public static void main(String[] args) {
		Connection con=null;
		Scanner scn= new Scanner(System.in);
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Loading Driver");
			con=DriverManager.getConnection(dburl);
			if(con!=null)
			{
				System.out.println("Connection created");
			}
			else {
				System.out.println("Try again");
			}
			System.out.println("Welcome to Hotel Reservation ");
			while(true)
			{
				System.out.println("Choose an Option...");
				System.out.println("1.Chech-In 2.Update Reservation 3.Check-Out 4.Get Reservation "+"5.List Of All Reaservation 6.Exit");
				System.out.println("Enter a Choice");
				int choice=scn.nextInt();
				if(choice==6)
				{
					System.out.println("Exit from Reservation");
					break;
				}
				switch(choice)
				{
				case 1: System.out.println("Welcome to Check-In");
				Hotel_DAO.add(con, scn);
				break;
				case 2: System.out.println("Welcome to Update Reservations");
				Hotel_DAO.update(con, scn);
				break;		
				case 3: System.out.println("Welcome to Check_out");
				Hotel_DAO.delete(con, scn);
				break;		
				case 4: System.out.println("Get Reservations");
				Hotel_DAO.getReservation(con, scn);
				break;		
				case 5: System.out.println("List of All Reservations");
				Hotel_DAO.getAll(con);
				break;			
				}
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
