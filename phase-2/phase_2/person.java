package phase_2;

public abstract class person {

	protected int id;
	protected String name;
	protected String phone;
	protected String birthDate;
	public person(int id,String name, String phone,String birthDate ) {
		this.id =id;
		this.name = name;
		this.phone = phone;
		this.birthDate = birthDate;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getPhone() {
		return phone;
	}
	public int getAge() throws NoObjectFoundException{
		if (birthDate == null || birthDate.length() < 4) {
	        return 0; 
	    }
		int year = (birthDate.charAt(0) - '0') * 1000 +
	               (birthDate.charAt(1) - '0') * 100 +
	               (birthDate.charAt(2) - '0') * 10 +
	               (birthDate.charAt(3) - '0');
		int age = 2026 - year;

	    return age;
        
	}
     public abstract void display();
	

}


