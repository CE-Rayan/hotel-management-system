package phase_2;

public class employee extends person implements Interface {
	
	protected double salary;
    protected int overTime;

    public employee(int id, String name, String phone, String birthDate, double salary, int overTime) throws IllegalArgumentException{
        super(id, name, phone, birthDate);
		if(salary<0)
            throw new IllegalArgumentException("must be positive number!");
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


