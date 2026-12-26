package phase_2;
import java.util.*;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.File;
import java.io.IOException;


public class Hotel {

    private node headRo;
    private node headRe;
    private node headP;
    private String name;
    private String Street;

    private int numOfRoom;
    private  int numOfRes;
    private int numOfP;

    public Hotel() {
        headRo = null;
        headRe = null;
        headP = null;
    }

    public Hotel(String name, String street) {
        this.name = name;
        this.Street = street;
        this.headRo = null;
        this.headP = null;
        this.headRe = null;
        this.numOfRoom = 0;
        this.numOfRes = 0;
        this.numOfP = 0;
    }
    public Hotel(Hotel h) {
        this.name = h.name;
        this.Street = h.Street;
    }

  
    public void InsertRoomEnd(room r) {
        node nodeRo = new node(r);
        if (headRo == null) {
            headRo = nodeRo;
        } else {
            node cur = headRo;
            while (cur.getNextRo() != null) {
                cur = cur.getNextRo();
            }
            cur.setNextRo(nodeRo);
        }
        numOfRoom++;
    }

    public void InsertRoomFront(room r) {
        node nodeRo = new node(r);
        nodeRo.setNextRo(headRo);
        headRo = nodeRo;
        numOfRoom++;
    }

  
    public void InsertResEnd(reservation r) {
        node nodeRe = new node(r);
        if (headRe == null) {
            headRe = nodeRe;
        } else {
            node cur = headRe;  
            while (cur.getNextRe() != null) {
                cur = cur.getNextRe();
            }
            cur.setNextRe(nodeRe);
        }
        numOfRes++;
    }

    public void InsertResFront(reservation r) {
        node nodeRe = new node(r);
        nodeRe.setNextRe(headRe); 
        headRe = nodeRe;
        numOfRes++;
    }

    public void InsertPerson(person p) { 
        node nodeP = new node(p);
        nodeP.setNextP(headP);
        headP = nodeP;
        numOfP++;
    }

    public void processBooking(reservation re, room r,int days,customer c) {
       re = new reservation(r,c,days);
    		   c.makeReservation(r,days);
        this.InsertResFront(re);
        re.calculatePrice();
    }

    
    public void displayRooms() {
        node cur = headRo;
        while (cur != null) {
            cur.getDataRo().display();
            cur = cur.getNextRo();
            }
    }

    public void displayPersoninfo() {
        node cur = headP;
        while (cur != null) {
            cur.getDataP().display();
            cur = cur.getNextP(); 
        }
    }

   

 
    public void RemoveRoom(room r) throws NoObjectFoundException {
        if (headRo == null) throw new NoObjectFoundException("No Room Found");

        if (headRo.getDataRo().getRoomNumber() == r.getRoomNumber() &&
            headRo.getDataRo().getRoomFloor() == r.getRoomFloor()) {
            headRo = headRo.getNextRo();
            numOfRoom--;
            return;
        }
        node cur = headRo;
        while (cur.getNextRo() != null) {
            if (cur.getNextRo().getDataRo().getRoomNumber() == r.getRoomNumber() &&
                cur.getNextRo().getDataRo().getRoomFloor() == r.getRoomFloor()) {
                cur.setNextRo(cur.getNextRo().getNextRo());
                numOfRoom--;
                return;
            }
            cur = cur.getNextRo();
        }
        throw new NoObjectFoundException("Room not found.");
    }

    public void RemoveRes(reservation r) throws NoObjectFoundException {
        if (headRe == null) throw new NoObjectFoundException("No Reservation Found");

        if (headRe.getDataRe().getReservationId() == r.getReservationId()) {
            headRe = headRe.getNextRe();
            numOfRes--;
            return;
        }
        node cur = headRe;
        while (cur.getNextRe() != null) {
            if (cur.getNextRe().getDataRe().getReservationId() == r.getReservationId()) {
                cur.setNextRe(cur.getNextRe().getNextRe());
                numOfRes--;
                return;
            }
            cur = cur.getNextRe();
        }
        throw new NoObjectFoundException("Reservation not found.");
    }

    public void RemovePerson(person p) throws NoObjectFoundException {
        if (headP == null) throw new NoObjectFoundException("No Person Found");

        if (headP.getDataP().getId() == p.getId()) {
            headP = headP.getNextP();
            numOfP--;
            return;
        }
        node cur = headP;
        while (cur.getNextP() != null) {
            if (cur.getNextP().getDataP().getId() == p.getId()) {
                cur.setNextP(cur.getNextP().getNextP());
                numOfP--;
                return;
            }
            cur = cur.getNextP();
        }
        throw new NoObjectFoundException("Person not found.");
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


public void saveRoomsToFile(String fileName) {
	try (PrintWriter out = new PrintWriter(new FileWriter(fileName))) {
        node cur = headRo;
        
        while (cur != null) {
            room r = cur.getDataRo();
            if(r!=null) {
            	 out.println(r.getRoomFloor() + " " + r.getPricePerNight() + " " + r.getRoomNumber() + " " + r.isAvailable());
                 
            }
            cur = cur.getNextRo();
        
        }
        
        System.out.println("Rooms saved to file successfully.");
    }
	catch (IOException e) {
        System.out.println("Logic Error: Could not write to file. " + e.getMessage());
    }
}


    public void loadRoomsFromFile(String fileName) {
        
            File f = new File(fileName);
            this.headRo = null; 
            this.numOfRoom = 0;
            try (Scanner reader = new Scanner(f)){
            while (reader.hasNext()) {
                int floor = reader.nextInt();
                double price = reader.nextDouble();
                int num = reader.nextInt();
                boolean avail = reader.nextBoolean();
                if (!isRoomExists(num)) { 
                    room r = new room(floor, price, num, avail);
                    this.InsertRoomEnd(r);
                } else {
                	System.out.println("Room " + num + " already exists Skipping");
                   
                }
            }
            System.out.println("Rooms loaded successfully");
            }  
        catch (Exception e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }
    }
    boolean isRoomExists(int roomNumber) {
        node cur = headRo;
        while (cur != null) {
            if (cur.getDataRo().getRoomNumber() == roomNumber) {
                return true; 
            }
            cur = cur.getNextRo();
        }
        return false;
    }

	public node getHeadRo() {
		
		return headRo;
	}

	public node getHeadP() {
		// TODO Auto-generated method stub
		return headP;
	}

		/*public room[] getRoomList() {
			return roomList;
		}

		public reservation[] getResList() {
			return resList;
		}

		public void setRoomList(room[] roomList) {
			this.roomList = roomList;
		}
		
	


		public void RemoveRoomEnd() {
			if (headRo == null)
				return;
			if(headRo.getNextRo()==null) {
				headRo = null;
					numOfRoom--;
				return;
				}
			node pre=headRo;
			node cur=headRo.getNextRo();
			while(cur.getNextRo()!=null) {
				pre = pre.getNextRo();
				cur = cur.getNextRo();
			}
			pre.setNextRo(null);
			
				numOfRoom--;

		}
		
		public void RemoveResEnd() {
			if (headRe == null)
				return;
			if(headRe.getNextRe()==null) {
				headRe = null;
				
					numOfRes--;
				return;}
			node pre=headRe;
			node cur=headRe.getNextRe();
			while(cur.getNextRe()!=null) {
				pre = pre.getNextRe();
				cur = cur.getNextRe();
			}
			pre.setNextRe(null);
			
				numOfRes--;
		}*/
		/*public boolean confirmReservation(reservation re) {
		
		if(resList.length > numOfRes ) {
			resList[numOfRes++] = re;
			
			return true;}
		
		return false;
		
	}
	
	
	/*public boolean cancelRes(reservation r) {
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
	}*/
		/*public void RemoveRoomFront() {
		headRo = headRo.getNextRo();
		if(numOfRoom!=0)
			numOfRoom--;
	}
	
	public void RemoveResFront() {
		headRe =headRe.getNextRe();
	}*/
	
		

}
