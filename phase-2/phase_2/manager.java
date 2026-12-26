package phase_2;

public class manager extends employee {
	

    public manager(int id, String name, String phone, String birthDate, double salary, int overTime) throws NoObjectFoundException {
        super(id, name, phone, birthDate, salary, overTime);
		try{
			this.id=id;
			 this.phone=phone;

			}catch(IllegalArgumentException e){
				System.out.println(e.getMessage());

			}catch(Exception e){
					System.out.print(e.getMessage());
			}
				
			
		}

    public void addRoom(room room, Hotel h) {
        h.InsertRoomFront(room);
    }

    public void removeRoom(room r, Hotel h) {
       try {
    	   h.RemoveRoom(r);
		   System.out.println("Room removed successfully");
       }catch(NoObjectFoundException e) {
    	   System.out.println(e.getMessage());
       }
    }

    public void generateReport() {
        System.out.println("Generating Hotel Performance Report...");
        
    }
    public void display() {
        System.out.println("ID                      "+id);
        System.out.println("Manager:             " + name );
        System.out.println("Salary:                " + salary);
        System.out.println("phone number:           "+phone);
        System.out.println("Overtime Hours:           "+overTime);
        System.out.println("Total Bonus:    " + calculateBonus());
        System.out.println("===================================");
    }

}


