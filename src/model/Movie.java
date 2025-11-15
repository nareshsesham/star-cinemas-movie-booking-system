package model;

import org.Exceptions.seatUnavailableException;

public class Movie {
	private String movieId;
	private String movieName;
	private String theatrName;
	private int totalSeats;
	private int availableSeats;
	public Movie(String movieName,String theatrName, int totalSeats) throws IllegalArgumentException
	{
		if(movieName.length()>55)
		{
			throw new IllegalArgumentException("Invalid movie name (1–55 characters).");
		}
		if(theatrName==null)
		{
			throw new IllegalArgumentException("theatr name cannot be empty");
		}
		if(totalSeats<50)
		{
			throw new IllegalArgumentException("total seats must be below 50");
		}
		this.movieName=movieName;
		this.theatrName=theatrName;
		this.totalSeats=totalSeats;
		this.availableSeats=totalSeats;
		this.movieId=generateMovieId();
	}
	public  void  bookSeat() throws seatUnavailableException
	{
		if(availableSeats<=0)
		{
			throw new seatUnavailableException("no seats are available");
		}
		else
		{
			availableSeats--;
		}
	}
	public  void cancelSeat()
	{
		if(availableSeats<totalSeats)
		{
			availableSeats++;
		}
	}
	public void getMovieDetails()
	{
		System.out.println("MOVIE NAME :"+movieName);
		System.out.println("MOVIE ID :"+movieId);
		System.out.println("THEATRE NAME :"+theatrName);
		System.out.println("TOTAL SEATS :"+totalSeats);
		System.out.println("AVAILABLE SEATS :"+availableSeats);
	}
	public  String generateMovieId()
	{
		String movieId=movieName.charAt(0)+""+movieName.charAt(1)+""+totalSeats;
		return movieId;
	}
	@Override
	public String toString() {
		return "**************Movie Details *************"
				+"\n"+" movieId :" + movieId +"\n"+" movieName :" + movieName + "\n"+" theatrName :" + theatrName + "\n"+" totalSeats :"
				+ totalSeats + "\n"+" availableSeats :" + availableSeats;
	}
	public String getMovieName() {
		return movieName;
	}
	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}
	public String getTheatrName() {
		return theatrName;
	}
	public void setTheatrName(String theatrName) {
		this.theatrName = theatrName;
	}
	public int getTotalSeats() {
		return totalSeats;
	}
	public void setTotalSeats(int totalSeats) {
		this.totalSeats = totalSeats;
	}
	public int getAvailableSeats() {
		return availableSeats;
	}
	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}
	public String getMovieId() {
		return movieId;
	}
	public void setMovieId(String movieId)
	{
		this.movieId=movieId;
	}
}

