package ui;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import org.Exceptions.InvalidIdExcpeption;
import org.Exceptions.InvalidIndexException;

import model.Movie;
import service.MovieBookingSystem;


public class TheatreOwnersMainClass {
	public static void main(String[] args) throws InvalidIndexException, InvalidIdExcpeption {
		MovieBookingSystem mbs=new MovieBookingSystem();
		Scanner s=new Scanner(System.in);
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=
			DriverManager.getConnection("jdbc:mysql://localhost:3306/star_cinemas?user=root&password=9336s.n.r");
			while(true)
			{
			System.out.println("*****************HELLO THEATRE OWNERS WELCOME  TO STAR CINEMAS Movie Booking System****************");
			System.out.println("enter which operation you want to perform");
			System.out.println("1.ADD A MOVIE");
			System.out.println("2.DELETE A MOVIE");
			System.out.println("3.VIEW MOVIES");
			System.out.println("4.UPDATE MOVIES");
			System.out.println("5.EXIT");
			int option=s.nextInt();
			s.nextLine();
			switch(option)
			{
			case 1:System.out.println("enter how many movies you want to add");
			       int nmovies=s.nextInt();
			       s.nextLine();
			       for(int i=1;i<=nmovies;i++)
			       {
			    	   System.out.println("enter movie name");
			    	   String movie=s.nextLine();
			    	   System.out.println("enter theatre name");
			    	   String theatre=s.nextLine();
			    	   System.out.println("enter total seats");
			    	   int seats=s.nextInt();
			    	   s.nextLine();
			    	   Movie m=new Movie(movie,theatre,seats);
			    	   mbs.addMovie(m);
			    	   String insert="insert into movie values(?,?,?,?)";
			    	   PreparedStatement ps=connection.prepareStatement(insert);
			    	   ps.setString(1,m.getMovieId());
			    	   ps.setString(2,m.getMovieName());
			    	   ps.setString(3,m.getTheatrName());
			    	   ps.setInt(4, m.getTotalSeats());
			    	   ps.executeUpdate();
			    	   System.out.println("movie added succesfully");
			       }
			break;
			case 2:System.out.println("enter the movie id you want to delete");
			       String id=s.next();
			       String delete="delete from movie where movie_Id=?";
			       PreparedStatement pd=connection.prepareStatement(delete);
			       pd.setString(1,id);
			       int row=pd.executeUpdate();
			       if(row>0)
			       {
			    	   System.out.println("deleted succesfully");
			       }
			       else
			       {
			    	   throw new InvalidIdExcpeption("enter correct id");
			       }
			break;
			case 3:String select="select *from movie";
			       Statement st=connection.createStatement();
			       ResultSet rs=st.executeQuery(select);
			       while(rs.next())
			       {
			    	   Movie m=new Movie(rs.getString(2),rs.getString(3),rs.getInt(4));
			    	   m.setMovieId(rs.getString(1));
			    	   System.out.println("************movie details**************");
			    	   System.out.println("movie id :"+rs.getString(1));
			    	   System.out.println("movie name :"+rs.getString(2));
			    	   System.out.println("theatre name :"+rs.getString(3));
			    	   System.out.println("total seats :"+rs.getInt(4));
			    	   mbs.addMovie(m);
			    	   
			       }
			break;
			case 4:System.out.println("enter the movie id you want to update");
			       String mid=s.next();
			       s.nextLine();
			       System.out.println("enter new movie");
			       String moviename=s.nextLine();
			       System.out.println("enter theatre name");
			       String theatre=s.nextLine();
			       System.out.println("enter total number of seats");
			       int seats=s.nextInt();
			       s.nextLine();
			       Movie m=new Movie(moviename, theatre, seats);
			       String update="update movie set movie_Id=?,theatre_Name=?,movie_Name =? where movie_Id=?";
			       PreparedStatement ps=connection.prepareStatement(update);
			       ps.setString(1,m.getMovieId());
			       ps.setString(2,theatre);
			       ps.setString(3,moviename);
			       ps.setString(4,mid);
			       int rows=ps.executeUpdate();
			       if(rows>0)
			       {
			    	   System.out.println("movie updated succesfully");
			       }
			       else
			       {
			    	   throw new InvalidIdExcpeption("enter correct id");
			       }
			break;
			case 5:System.exit(0);
			       System.out.println("exiting......");
			break;
		    default:System.out.println("choose options in between 1-5");  
		}
		}
		} catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	}
}
		       