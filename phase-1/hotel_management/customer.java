package hotel_management;

class customer extends person{
	 private reservation[]res;
	 private int numOfRes;
	 private int loyaltypoints;
	public customer(int id, String name, String phone, String birthDate) {
		super(id, name, phone, birthDate);
		this.res =  new reservation[10];
		this.numOfRes = 0;
	}
	public void addReservation(reservation r) {
		if(numOfRes< res.length) {
			res[numOfRes++] =r;
		}
		}
	public void cancelReservation(int rnum) {
	    for (int i = 0; i < numOfRes; i++) {
	       
	        if (res[i].getRoom().getRoomNumber() == rnum) {
	        	res[i].getRoom().setAvailable(true);
	           
	            if (this.loyaltypoints >= 10) {
	                this.loyaltypoints -= 10;
	            }
	            
	           
	            res[i] = res[numOfRes - 1];
	            res[numOfRes - 1] = null;
	            numOfRes--; 
	            
	            System.out.println(" Reservation for room " + rnum + " canceled.");
	            return; 
	        }
	    }
	   
	    System.out.println("Error: No reservation found for room " + rnum);
	}
		public boolean isAdult() {
	        return getAge() >= 18;
	    }
		public reservation makeReservaation(room r, int days) {
			reservation newRes = new reservation(r, null, days);
			 r.setAvailable(false);
	        addReservation(newRes);
	        this.loyaltypoints += 10;
	        return newRes;
	    }
		public double applyDiscount(double price) {
		    if (this.loyaltypoints >= 100) {
		        System.out.println("VIP Discount Applied!");
		        return price * 0.90; 
		    }
		    return price;
		}
		
		public void display() {
	        System.out.println("ID                      "+id);
	        System.out.println("customer Name:          " + name );
	        System.out.println("Age:                     " + getAge() );
	        System.out.println("phone number:           "+phone);
	        System.out.println("Current Booked Rooms:");
	        int activeBookingsCount = 0;
	        for (int i = 0; i < numOfRes; i++) {
	        if (res[i] != null && !res[i].getRoom().isAvailable()) {
	            System.out.println("Room Number: " + res[i].getRoom().getRoomNumber() + 
	                               " (Price: " + res[i].getRoom().getPricePerNight() + ")");
	            activeBookingsCount++;
	        }
	    }

	    if (activeBookingsCount == 0) {
	        System.out.println("No active bookings.");
	    }
	        System.out.println("Current Loyalty Points: " + loyaltypoints);
	        System.out.println("Current Bookings: " + numOfRes);
	        System.out.println("===================================");
	    }

}
