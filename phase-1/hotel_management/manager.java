package hotel_management;

	class Manager extends employe {

	    public Manager(int id, String name, String phone, String birthDate, double salary, int overTime) {
	        super(id, name, phone, birthDate, salary, overTime);
	    }

	    public void addRoom(room room, Hotel h) {
	        h.addRoom(room);
	    }

	    public void removeRoom(room room, Hotel h) {
	        h.removeRoom(room);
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


