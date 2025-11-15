package model;

public class Viewer {
	private String viewerId;
	private String name;
	private long mobileNumber;
	private String ticketStatus=null;
	private String bookedMovieId=null;
	public Viewer(String name,long mobileNumber)
	{
		this.name=name;
		this.mobileNumber=mobileNumber;
		this.viewerId=viewerId();
		this.ticketStatus="not booked";
	}
	public void getViewerDetails()
	{	
		System.out.println("VIEWER NAME :"+name);
		System.out.println("VIEWER ID :"+viewerId);
		System.out.println("MOBILE NUMBER :"+mobileNumber);
		System.out.println("TICKET STATUS :"+ticketStatus);
	}
	public String viewerId()
	{
		String id=name.charAt(0)+""+name.charAt(1)+""+name.charAt(2)+""+mobileNumber%1000;
		return id;
	}
	@Override
	public String toString() {
		return "****************************Viewer Details********************************"
				+ "\n"+" viewerId :" + viewerId + "\n"+" name :" + name + "\n"+" mobileNumber :" + mobileNumber +"\n"+ " ticketStatus :"
				+ ticketStatus;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getTicketStatus() {
		return ticketStatus;
	}
	public void setTicketStatus(String ticketStatus) {
		this.ticketStatus = ticketStatus;
	}
	public String getViewerId() {
		return viewerId;
	}
	public String getBookedMovieId() {
		return bookedMovieId;
	}
	public void setBookedMovieId(String bookedMovieId) {
		this.bookedMovieId = bookedMovieId;
	}
	public void setViewerId(String viewerId) {
		this.viewerId = viewerId;
	}
}
