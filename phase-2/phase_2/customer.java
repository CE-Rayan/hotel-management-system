package phase_2;

public class customer extends person {
	
	private node headRe;
	 private int numOfRes;
	 private int loyaltypoints;
	 private int activeBookingsCount;
	public customer(int id, String name, String phone, String birthDate) {
			super(id, name, phone, birthDate);
		try{
				this.id=0;
				 this.phone=null;
 
				}catch(IllegalArgumentException e){
					System.out.println(e.getMessage());

				}catch(Exception e){
						System.out.print(e.getMessage());
				}
					
				
			
		
	
		this.numOfRes = 0;
	}
	
		
		public void makeResFront(reservation r) {
			node nodeRe = new node(r);
			if(headRe!=null)
				nodeRe.setNextRe(headRe);
	
				headRe = nodeRe;
			numOfRes++;
	}
		
		public void cancelResFront() throws NoObjectFoundException{
			if(numOfRes==0)
				throw new  NoObjectFoundException("No Room Found");
			
			headRe =headRe.getNextRe();
			if(numOfRes!=0)
				numOfRes--;
				
		}
		
		
		
		public void cancelRes(int rn) {
			
			if (headRe == null) {
				System.out.println("No Reservation Found.");
				return;}
			if (headRe.getDataRe().getReservationId() == rn) {
		        headRe = headRe.getNextRe();
		        numOfRes--; // تحديث عدد الحجوزات [cite: 117]
		        System.out.println("Your Reservation Is Now Canceled");
		        return;
		    }
				node cur = headRe;
				while(cur.getNextRe()!=null) {
					if(cur.getNextRe().getDataRe().getReservationId()==rn) {
						cur.setNextRe(cur.getNextRe().getNextRe());
						numOfRes--;
						System.out.println("Your Reservation Is Now Canceled ");
						return;
					}
					cur = cur.getNextRe();
						
				}
				System.out.println("Reservation ID " + rn + " not found");
			
		}
		
		
		
            public void RemoveRes(reservation r) throws NoObjectFoundException {
			
			if (headRe == null) {
				
				throw new NoObjectFoundException("No Reservation Found");
				
				}
			 if (headRe.getDataRe().getReservationId()==r.getReservationId() ) {
				headRe=headRe.getNextRe();
				numOfRes--;
				System.out.println("Your Reservation Is Now Canceled ");
				return;
			} 
				node cur = headRe;
				while(cur.getNextRe()!=null) {
					if(cur.getNextRe().getDataRe().getReservationId()==r.getReservationId()) {
						cur.setNextRe(cur.getNextRe().getNextRe());
						numOfRes--;
						
						System.out.println("Your Reservation Is Now Canceled ");
						return;
					}
					cur = cur.getNextRe();
					}	
				throw new NoObjectFoundException("Reservation ID " + r.getReservationId() + " not found");
					
		}
		
	
		public boolean isAdult() throws NoObjectFoundException {
	        return getAge() >= 18;
	    }
		public reservation makeReservation(room r, int days) {
			reservation newRes = new reservation(r, null, days);
			 r.setAvailable(false);
			
	        this.loyaltypoints += 10;
	        activeBookingsCount++;
	        numOfRes++;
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
			
		      
			 

	    if (activeBookingsCount == 0) {
	        System.out.println("No active bookings.");
	    }
	        System.out.println("Current Loyalty Points: " + loyaltypoints);
	        System.out.println("Current Bookings: " + numOfRes);
	        System.out.println("===================================");
	        activeBookingsCount++;
		}
		 
}


