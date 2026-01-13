package com.myproject.programs;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.Scanner;

public class Hotel_DAO 
{
	public static void add(Connection con,Scanner scn)
	{
		try
		{
			System.out.println("Enter ID : ");
			int id=scn.nextInt();
			scn.nextLine();
			System.out.println("Enter Name : ");
			String name=scn.next();
			System.out.println("Enter Contact : ");
			long contact=scn.nextLong();
			System.out.println("Enter Room No :" );
			int room=scn.nextInt();
//			date?
			String query="INSERT INTO RESERVATIONS (ID,NAME,CONTACT_NO ,ROOM_NO) VALUES(?,?,?,?)";
			PreparedStatement pstm=con.prepareStatement(query);
			pstm.setInt(1, id);
			pstm.setString(2, name);
			pstm.setLong(3, contact);
			pstm.setInt(4, room);
			int count=pstm.executeUpdate();
			if(count!=0)
			{
				System.out.println("Reservation completed");
				System.out.println("Enjoy our service");
			}
			else {
				System.out.println("Try Again!!");
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	public static void update(Connection con,Scanner scn)
	{
		try
		{
			
			System.out.println("Enter Name : ");
			String name=scn.next();
			System.out.println("Enter Contact : ");
			long contact=scn.nextLong();
			System.out.println("Enter Room No :" );
			int room=scn.nextInt();
			System.out.println("Enter ID : to update the reservation :");
			int id =scn.nextInt();
			String query="UPDATE RESERVATIONS SET NAME=?,CONTACT_NO=?, ROOM_NO=? WHERE ID=?";
			PreparedStatement pstm=con.prepareStatement(query);
			
			pstm.setString(1, name);
			pstm.setLong(2, contact);
			pstm.setInt(3, room);
			pstm.setInt(4, id);
			int count=pstm.executeUpdate();
			if(count!=0)
			{
				System.out.println("Reservation Updated");
				
			}
			else {
				System.out.println("Try Again !! Invalid ID..... Found in History");
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void delete(Connection con,Scanner scn)
	{
		try
		{
			System.out.println("Enter ID :" );
			int id=scn.nextInt();
			String query="DELETE FROM RESERVATIONS WHERE ID=?";
			PreparedStatement pstm=con.prepareStatement(query);
			pstm.setInt(1, id);
			int count=pstm.executeUpdate();
			if(count!=0)
			{
				System.out.println("Reservation deleted !..");
			}
			else
			{
				System.out.println("Try Again!..");
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void getReservation(Connection con,Scanner scn)
	{
		try
		{
			System.out.println("Enter ID : ");
			int id=scn.nextInt();
			String query="SELECT * FROM RESERVATIONS WHERE ID=?";
			PreparedStatement pstm= con.prepareStatement(query);
			pstm.setInt(1, id);
			ResultSet rs=pstm.executeQuery();
			System.out.println("ID \t Name \t Contact \t Room \t Date");
			System.out.println("-----------------------------------------------");
			if(rs.next())
			{
				int id1=rs.getInt(1);
				String name=rs.getString(2);
				long contact=rs.getInt(3);
				int room =rs.getInt(4);
				Timestamp ts=rs.getTimestamp(5);
				System.out.println(id1+"\t"+name+"\t"+contact+"\t"+room+"\t"+ts);
			
			}
			else {
				System.out.println("Try again");
				
			}
			System.out.println("----------------------------------------------------------");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void getAll(Connection con)
	{
		try
		{
			
			String query="SELECT * FROM RESERVATIONS ";
			Statement stmt=con.createStatement();
			
			ResultSet rs=stmt.executeQuery(query);
			System.out.println("ID \t Name \t Contact \t Room \t Date");
			System.out.println("-----------------------------------------------------------------");
			while(rs.next())
			{
				int id1=rs.getInt(1);
				String name=rs.getString(2);
				long contact=rs.getInt(3);
				int room =rs.getInt(4);
				Timestamp ts=rs.getTimestamp(5);
				System.out.println(id1+"\t"+name+"\t"+contact+"\t"+room+"\t"+ts);
			
			}
			
			System.out.println("-------------------------------------------------------------"
					+ "--");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
