package hotel_management;

public class room {
	
		private int roomFloor;
		private double pricePerNight;
		private boolean isAvailable;
		private int roomNumber;
		public room(int roomFloor, double pricePerNight, int roomNumber, boolean isAvailable) {
			this.isAvailable = isAvailable;
			this.roomFloor = roomFloor;
			this.pricePerNight = pricePerNight;
			this.roomNumber = roomNumber;
		}
		public void bookRoom() {
			isAvailable = false; 
			}
		
		public void releaseRoom() {
			this.isAvailable = true;
			System.out.println("Room " + roomNumber + " is now available.");
		}

		public double calcPrice(int days) {
			double price = pricePerNight*days;
			return price;
		}

		public int getRoomFloor() {
			return roomFloor;
		}
		public void setRoomID(int roomFloor) {
			this.roomFloor = roomFloor;
		}
		public double getPricePerNight() {
			return pricePerNight;
		}
		public void setPricePerNight(double pricePerNight) {
			this.pricePerNight = pricePerNight;
		}
		public boolean isAvailable() {
			return isAvailable;
		}
		public void setAvailable(boolean isAvailable) {
			this.isAvailable = isAvailable;
		}
		public int getRoomNumber() {
			return roomNumber;
		}
		public void setRoomNumber(int roomNumber) {
			this.roomNumber = roomNumber;
		}
		public void display() {
		System.out.println("Room info: Floor: "+roomFloor+"\nNightly Price: "+pricePerNight+"\nRoom Number: "+roomNumber + "\n Available: "+ isAvailable);	
		}


		}


