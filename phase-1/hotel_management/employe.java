package hotel_management;

public class employe extends person implements Interface {
	protected double salary;
    protected int overTime;

    public employe(int id, String name, String phone, String birthDate, double salary, int overTime) {
        super(id, name, phone, birthDate);
        this.salary = salary;
        this.overTime = overTime;
    }

    public void checkInGuest(reservation res) {
        System.out.println("Checking in reservation: " + res.getReservationId());
    }

 
    public void setOverTime(int overTime) {
		this.overTime = overTime;
	}

	public double calculateBonus() {
        return overTime * 100.0;
    }


    public void display() {
        System.out.println("ID                      "+id);
        System.out.println("Employee:               " + name );
        System.out.println(" Salary:                " + salary);
        System.out.println("phone number:           "+phone);
        System.out.println("Overtime Hours:           "+overTime);
        System.out.println("Total Bonus:    " + calculateBonus());
        System.out.println("===================================");		
    }

}
