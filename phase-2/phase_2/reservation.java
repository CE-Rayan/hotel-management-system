package phase_2;

public class reservation {
	private int reservationId;
	private String checkInDate;
	private int days;
	private String checkOutDate;
	private customer Customer;
	private room Room;
	public reservation(room Room,int reservationId, String checkInDate,String checkOutDate, int days) {
		this.Room = Room;
		this.reservationId = reservationId;
		this.checkInDate = checkInDate;
		this.days = days;
		this.checkOutDate = checkOutDate;
	}
	public reservation(room r, customer c, int days) {
        this.Room = r;
        this.setCustomer(c);
        this.days = days;
        this.checkInDate = "";
        this.checkOutDate = "";
    }
	public reservation() {
		Room=null;
		 this.setCustomer(null);
	        this.days =0;
	        this.checkInDate = "";
	        this.checkOutDate = "";
	}
	public void cancelReservation() {
	    if (this.Room != null) {
	        this.Room.releaseRoom();
	    }
	}

	public int getReservationId() {
		return reservationId;
	}

	public void setReservationId(int reservationId) {
		this.reservationId = reservationId;
	}

	public String getCheckInDate() {
		return checkInDate;
	}

	public void setCheckInDate(String checkInDate) {
		this.checkInDate = checkInDate;
	}

	public int getDays() {
		return days;
	}

	public void setDays(int days) {
		this.days = days;
	}

	public String getCheckOutDate() {
		return checkOutDate;
	}

	public void setCheckOutDate(String checkOutDate) {
		this.checkOutDate = checkOutDate;
	}

	public double calculatePrice() {
		 double price = Room.calcPrice(days)*this.days;
		 return price;
		
	}
	public room getRoom() {
		return Room;
	}

	public void setRoom(room room) {
		Room = room;
	}

	public void display() {
		System.out.println("Reservation info:"
				+ " Reservation ID :"+
	reservationId+"\nCheck In Date: "+
				checkInDate+"\nCheck Out Date: "+
	checkOutDate+"\nTotal Price: "+calculatePrice());
	}
	public customer getCustomer() {
		return Customer;
	}
	public void setCustomer(customer customer) {
		Customer = customer;
	}

	

}


