package ui;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import org.Exceptions.InvalidIdExcpeption;

import model.Movie;
import model.Viewer;
import service.MovieBookingSystem;

public class AudienceMainClass {
	public static void main(String[] args) throws Exception {
		MovieBookingSystem mbs=new MovieBookingSystem();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=
			DriverManager.getConnection("jdbc:mysql://localhost:3306/star_cinemas?user=root&password=9336s.n.r");
			String loadViewers="select*from viewer";
			Statement stv=connection.createStatement();
			ResultSet rsv=stv.executeQuery(loadViewers);
			while(rsv.next())
			{
				Viewer v=new Viewer(rsv.getString(2),rsv.getLong(3));
				v.setViewerId(rsv.getString(1));
				v.setTicketStatus(rsv.getString("ticket_status")); 
				v.setBookedMovieId(rsv.getString("booked_movie_id")); 
				mbs.addViewer(v);
			}
			String loadmovies="select *from movie";
			Statement stm=connection.createStatement();
			ResultSet rsm=stm.executeQuery(loadmovies);
			while(rsm.next())
			{
				Movie m=new Movie(rsm.getString(2),rsm.getString(3),rsm.getInt(4));
				m.setMovieId(rsm.getString(1));
				mbs.addMovie(m);
			}
		    while(true)
		    {
		    System.out.println("************ HELLO AUDIENCE...~WELCOME TO STAR CINEMAS MOVIE BOOKING SYSTEM~******************");
		    System.out.println("choose any one option below");
		    System.out.println(" 1.ADD A AUDIENCE ");
		    System.out.println(" 2.VIEW AUIDIENCE ");
		    System.out.println(" 3.UPDATE AUDIENCE ");
		    System.out.println(" 4.REMOVE AUDIENCE ");
		    System.out.println(" 5.BOOK TICKET ");
		    System.out.println(" 6.CANCEL TICKET ");
		    System.out.println(" 7.CHECK TICKET STATUS ");
		    System.out.println(" 8.EXIT ");
		    Scanner s=new Scanner(System.in);
		    int option=s.nextInt();
		    switch(option)
		    {
		    case 1:
		        System.out.println("how many audience you want to add");
		        int n = s.nextInt();
		        s.nextLine();

		        for(int i = 1; i <= n; i++)
		        {
		            System.out.println("enter your(viewer) name");
		            String name = s.nextLine();

		            System.out.println("enter phone number");
		            long number = s.nextLong();
		            s.nextLine();

		            Viewer v = new Viewer(name, number);
		            v.setTicketStatus("not booked");
		            v.setBookedMovieId(null);

		            mbs.addViewer(v);

		            String insert = "insert into viewer(viewer_Id, viewer_Name, mobile_Number, ticket_status, booked_movie_id) values(?,?,?,?,?)";
		            PreparedStatement pi = connection.prepareStatement(insert);

		            pi.setString(1, v.getViewerId());
		            pi.setString(2, v.getName());
		            pi.setLong(3, v.getMobileNumber());
		            pi.setString(4, "not booked");
		            pi.setString(5, null);

		            pi.executeUpdate();
		            System.out.println("viewer added successfully");
		        }
		     break;
		     case 2:String slectAll="select * from viewer";
		            Statement st=connection.createStatement();
		            ResultSet rs=st.executeQuery(slectAll);
		            while(rs.next())
		            {
		    	      System.out.println("************movie details**************");
		    	      System.out.println("viewer id :"+rs.getString(1));
		    	      System.out.println("viewer name :"+rs.getString(2));
		    	      System.out.println("mobile number :"+rs.getLong(3));
		    	    }
		     break;
		     case 3:
		    	    System.out.println("enter viewer id you want to update");
		    	    String id = s.next();
		    	    s.nextLine();

		    	    System.out.println("enter the new name");
		    	    String vname = s.nextLine();

		    	    System.out.println("enter the new mobile number");
		    	    long vnumber = s.nextLong();
		    	    s.nextLine();

		    	    Viewer v = new Viewer(vname, vnumber);

		    	    String update = "update viewer set viewer_Id=?, viewer_Name=?, mobile_Number=? where viewer_Id=?";
		    	    PreparedStatement pu = connection.prepareStatement(update);
		    	    pu.setString(1, v.getViewerId());
		    	    pu.setString(2, vname);
		    	    pu.setLong(3, vnumber);
		    	    pu.setString(4, id);

		    	    int rows = pu.executeUpdate();

		    	    if(rows > 0)
		    	    {
		    	        Viewer oldViewer = mbs.searchViewer(id);
		    	        if(oldViewer != null) {
		    	            oldViewer.setViewerId(v.getViewerId());
		    	            oldViewer.setName(vname);
		    	            oldViewer.setMobileNumber(vnumber);
		    	        }

		    	        System.out.println("updated succesfully");
		    	    }
		    	    else
		    	    {
		    	        System.out.println("enter correct details");
		    	    }
		    	break;
			 case 4:System.out.println("enter viewer  id you want to delete");
		            String vid=s.next();
		            String delete="delete from viewer where viewer_Id=?";
		            PreparedStatement pd=connection.prepareStatement(delete);
		            pd.setString(1, vid);
		            int rows2= pd.executeUpdate();
		            if(rows2>0)
		            {
		    	         System.out.println("deleted succefully");
		    	    }
		            else
		            {
		    	        throw new InvalidIdExcpeption("enter correct id");
		            }    
		    break;
		    case 5:String slectMovie="select * from movie";
                   Statement sta=connection.createStatement();
                   ResultSet rss=sta.executeQuery(slectMovie);
                   while(rss.next())
                   {  
                	   System.out.println("************movie details**************");
		    	       System.out.println("movie id :"+rss.getString(1));
		    	       System.out.println("movie name :"+rss.getString(2));
		    	       System.out.println("theatre name :"+rss.getString(3));
		    	       System.out.println("total seats :"+rss.getInt(4));
    	           }
		    	   System.out.println("enter movie id to book ticket"+"***************hint for movie id : 1.first two letters movie +total number of seat***********************");
		           String mid=s.next();
		           System.out.println("enter viewer id to book ticket");
		           String veid=s.next();
		           mbs.bookTicket(veid, mid);
		    break;
		    case 6:System.out.println("enter viewer id to cancel");
		           String cvid=s.next();
		           mbs.cancelTicket(cvid);
		    break;
		    case 7:System.out.println("enter viewer id");
		           String vvid=s.next();
			       System.out.println(mbs.ticketStatus(vvid));
			break;
		    case 8:System.exit(0);
		    break;
		    default:System.out.println("choose options in between 1-8");
		    }
		    }
		}
		catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}