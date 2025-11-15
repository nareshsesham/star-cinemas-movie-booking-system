package service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Scanner;

import org.Exceptions.InvalidIdExcpeption;

import model.Movie;
import model.Viewer;

public class MovieBookingSystem {
	Scanner s=new Scanner(System.in);
	static ArrayList<Movie> alm=new ArrayList<Movie>();
	static ArrayList<Viewer> alv=new ArrayList<Viewer>();
	public void addMovie(Movie movie)
	{
		alm.add(movie);
	}
	public void addViewer(Viewer viewer)
	{
		alv.add(viewer);
	}
	public Viewer getViewerByID(String viewerId)
	{
		for(Viewer v:alv)
		{
			if(v.getViewerId().equalsIgnoreCase(viewerId))
			{
				return v;
			}
		}
		return null;
	}
	public Movie getMovieByID(String movieId)
	{
		for(Movie m:alm)
		{
			if(m.getMovieId().equalsIgnoreCase(movieId))
			{
				return m;
			}
		}
		return null;
	}
	public void bookTicket(String viewerId,String movieId) throws Exception
	{
		Movie m=getMovieByID(movieId);
		Viewer v=getViewerByID(viewerId);
		if(v==null)
		{
			throw new Exception("viewer not found");
		}
		else if(m==null)
		{
			throw new Exception("movie not found");
		}
		else
		{
			m.bookSeat();
			v.setTicketStatus("booked");
			v.setBookedMovieId(movieId);
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/star_cinemas?user=root&password=9336s.n.r");
			String update = "UPDATE viewer SET ticket_status=?, booked_movie_id=? WHERE viewer_Id=?";
			PreparedStatement ps = con.prepareStatement(update);
			ps.setString(1, "booked");
			ps.setString(2, movieId);
			ps.setString(3, viewerId);
			ps.executeUpdate();
			System.out.println("Ticket booked succesfully for : "+v.getViewerId()+" for the : "+m.getMovieId());
		}
		
	}
	public void cancelTicket(String viewerId) throws Exception
	{
		Viewer v=getViewerByID(viewerId);
		if(v==null)
		{
			throw new Exception("viewer not found ");
		}
		else if(!v.getTicketStatus().equalsIgnoreCase("booked"))
		{
			throw new Exception("ticket not booked for cancel");
		}
		else
		{
			String movieId=v.getBookedMovieId();
			Movie m=getMovieByID(movieId);
			if(m==null)
			{
				throw new Exception("movie not found for cancellation");
			}
			m.cancelSeat();
			v.setTicketStatus("cancelled");
			v.setBookedMovieId("null");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/star_cinemas?user=root&password=9336s.n.r");
			String update = "UPDATE viewer SET ticket_status=?, booked_movie_id=NULL WHERE viewer_Id=?";
			PreparedStatement ps = con.prepareStatement(update);
			ps.setString(1, "cancelled");
			ps.setString(2, viewerId);
			ps.executeUpdate();
			System.out.println("ticket cancelled succesfully");
		}
	}
	public void  deleteMovieByMovieID(String id) throws InvalidIdExcpeption
	{
		ListIterator<Movie>ltr=alm.listIterator();
		boolean found=false;
		while(ltr.hasNext())
		{
			Movie m=ltr.next();
			if(m.getMovieId().equalsIgnoreCase(id))
			{
				ltr.remove();
			    found=true;
			    System.out.println("mvoie deleted succefully");
			    break;
			}
		}
		if(!found)
		{
			throw new InvalidIdExcpeption("enter correct id");
		}
	}
	public void updateMovieById(String id) throws InvalidIdExcpeption
	{
		ListIterator<Movie>ltr=alm.listIterator();
		boolean found=false;
		while(ltr.hasNext())
		{
			Movie m=ltr.next();
			if(m.getMovieId().equalsIgnoreCase(id))
			{
				System.out.println("enter new movie");
				String movie=s.next();
				System.out.println("enter new theatre");
				String theatre=s.next();
				System.out.println("enter total seats");
				int seats=s.nextInt();
				Movie m1=new Movie(movie,theatre,seats);
				ltr.set(m1);
				System.out.println("movie updated succesfully");
				found=true;
			}
		}
		if(!found)
		{
			throw new InvalidIdExcpeption("enter correct id");
		}
	}
	public void diplayAllMovies()
	{
		for(Movie m:alm)
		{
			System.out.println(m);
		}
	}
	public void displayAllAudience()
	{
		for(Viewer v:alv)
		{
			System.out.println(v);
		}
	}
	public void updateViewerById(String id) throws InvalidIdExcpeption
	{
		ListIterator<Viewer>ltr=alv.listIterator();
		boolean found=false;
		while(ltr.hasNext())
		{
			Viewer v=ltr.next();
			if(v.getViewerId().equalsIgnoreCase(id))
			{
				System.out.println("enter viewer name");
				String name=s.next();
				System.out.println("enter phone number");
				long number=s.nextLong();
				Viewer v1=new Viewer(name,number);
				ltr.set(v1);
				System.out.println("viewer updated succesfully");
				found=true;
			}
		}
		if(!found)
		{
			throw new InvalidIdExcpeption("enter correct id");
		}
	}
	public void  deleteViewerByViewerID(String id) throws InvalidIdExcpeption
	{
		ListIterator<Viewer>ltr=alv.listIterator();
		boolean found=false;
		while(ltr.hasNext())
		{
			Viewer v=ltr.next();
			if(v.getViewerId().equalsIgnoreCase(id))
			{
				ltr.remove();
			    found=true;
			    System.out.println("viewer deleted succefully");
			    break;
			}
		}
		if(!found)
		{
			throw new InvalidIdExcpeption("enter correct id");
		}
	}
	public String ticketStatus(String viewerID) throws InvalidIdExcpeption
	{
		for(Viewer  v:alv)
		{
			if(v.getViewerId().equalsIgnoreCase(viewerID))
			{
				return v.getTicketStatus();
			}
		}
		throw new InvalidIdExcpeption("enter correct id");
	}
	public Viewer searchViewer(String viewerId) {
	    for(Viewer v : alv) {   // viewers is your ArrayList<Viewer>
	        if(v.getViewerId().equals(viewerId)) {
	            return v;
	        }
	    }
	    return null;
	}
}
