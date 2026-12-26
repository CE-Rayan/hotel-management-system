package hotel_management;

public class Hotel {
	private String name;
	private String Street;
	private room[] roomList;
	private int numOfRoom;
	private reservation[] resList;
	private int numOfRes;
	
	public Hotel(String name, String street,int sizeRo,int sizeRe) {
		
		this.name = name;
		Street = street;
		roomList = new room[sizeRo];
		numOfRoom = 0;
		resList = new reservation[sizeRe];
		numOfRes = 0;
	}
	
	public Hotel(Hotel h) {
		
		this.name = h.name;
		this.Street = h.Street;
		
	}
	
	public boolean addRoom(room r) {
		if(roomList.length>numOfRoom) {
		   roomList[numOfRoom++] = r;
		return true;}
		else return false;
			
		
	}
	
	public boolean removeRoom(room r) {
	    for (int i = 0; i < numOfRoom; i++) {
	    	if (roomList[i].getRoomFloor() == r.getRoomFloor() && 
	                roomList[i].getRoomNumber() == r.getRoomNumber()) {
		roomList[i] = roomList[numOfRoom-1];
		roomList[numOfRoom] = null;
		numOfRoom--;
		return true;
	    	}
	    }
		
		return false;
					
	}
	
	
	public int getNumOfRoom() {
		return numOfRoom;
	}

	public void setNumOfRoom(int numOfRoom) {
		this.numOfRoom = numOfRoom;
	}

	public int getNumOfRes() {
		return numOfRes;
	}

	public void setNumOfRes(int numOfRes) {
		this.numOfRes = numOfRes;
	}

	public boolean confirmReservation(reservation re) {
		
		if(resList.length > numOfRes ) {
			resList[numOfRes++] = re;
			
			return true;}
		
		return false;
		
	}
	
	
	public boolean cancelRes(reservation r) {
	    for (int i = 0; i < numOfRes; i++) {
	        if (resList[i].getReservationId() == r.getReservationId() && 
	            resList[i].getCheckInDate().equals(r.getCheckInDate())) {
	            
	            resList[i].cancelReservation();


	            resList[i] = resList[numOfRes - 1];
	            
	           
	            resList[numOfRes - 1] = null;
	            numOfRes--; 

	            return true; 
	        }
	    }
	    return false; 
	}
	

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getStreet() {
		return Street;
	}
	public void setStreet(String street) {
		Street = street;

	}

	public room[] getRoomList() {
		return roomList;
	}

	public reservation[] getResList() {
		return resList;
	}

	public void setRoomList(room[] roomList) {
		this.roomList = roomList;
	}
	public void displayRooms() {
        for (int i = 0; i < numOfRoom; i++) roomList[i].display();
    }
}