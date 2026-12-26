package hotel_management;
import java.util.Scanner;
public class test {

	public static void main(String[] args) {
		Hotel Hotel = new Hotel("X Hotel", "Ksu", 100, 50);
		System.out.println("=================================================");
		System.out.println("Welcome to X Hotel ");
		System.out.println("=================================================");
		Scanner input = new Scanner(System.in);
		System.out.println("please identiy Your self:");
		System.out.print("ID: "); int iD = input.nextInt();
		System.out.print("name: "); String name = input.next();
		String phoneNumber ="";
		while (true) {
		    System.out.print("Enter Phone Number (10 digits): ");      // to confirm 10 digits
		    phoneNumber = input.next(); 

		   
		    if (phoneNumber.length() == 10) {
		        break; 
		    } else {
		        System.out.println("Error You must enter exactly 10 digits! try again!");
		        System.exit(0);
		        
		    }
		} 
		
		System.out.print("Birth Date(YYYY-MM-DD): "); String bDate = input.next();
		customer Guest = new customer(iD, name, phoneNumber, bDate);
		Manager mgr = new Manager(iD, name, phoneNumber, bDate,15000,0);
		employe emp = new employe(iD, name, phoneNumber, bDate,6000,0);
		int mainChoice =0;
		while (mainChoice !=4) {
			System.out.println("\n================ Main Menu ================");
            System.out.println("1. Customer (Booking)");
            System.out.println("2. Manager ");
            System.out.println("3. Employee ");
            System.out.println("4. Exit");
            System.out.print("Select Role: ");
            mainChoice = input.nextInt();
            switch(mainChoice) {
            case 1:                 //Customer menu
            	int choice=0;
            	while (choice != 4) {
            		System.out.println("customer : " +Guest.getName());
            		System.out.println("1. Make Reservation\n2. Cancel Reservation\n3. Display Profile\n4. Back");
            		choice =input.nextInt();
            		if(choice == 1) {
            			System.out.print("Room number: "); int rnum=input.nextInt();
            			room target = null;
            			for(int i=0; i<Hotel.getNumOfRoom(); i++) {                 //this is to find a room 
            				if (Hotel.getRoomList()[i].getRoomNumber() == rnum) {
                                target = Hotel.getRoomList()[i];
                                break;
                            }
                        }
                        
                        if (target != null && target.isAvailable()) {
                            System.out.print("Enter Nights: ");
                            int nights = input.nextInt();
                            reservation res = Guest.makeReservaation(target, nights);
                            Hotel.confirmReservation(res);
                            double finalPrice = res.calculatePrice();
                            System.out.println("Room booked successfully and the price: " +finalPrice);
                        } else {
                            System.out.println("Room not available or doesn't exist!");
                        }
                        
            			}
            		else if (choice == 2) { 
                        System.out.print("Enter Room Number to cancel: ");                      // this is to cancel a room 
                        int rnum = input.nextInt(); 
                        Guest.cancelReservation(rnum);
                    } 
                    else if (choice == 3) {
                    	Guest.display();
                    }
                }
                break;
                 
            case 2:                              //manager menu
            	int mChoice = 0;
                while (mChoice != 4) {
                    System.out.println("\n Manager: " + mgr.getName() );
                    System.out.println("1. Add Room\n2. Update My Overtime Hours\n3. Display Salary & Bonus\n4. Back");
                    System.out.print("Choice: ");
                    mChoice = input.nextInt();

                    if (mChoice == 1) {
                        System.out.print("New Room Number: ");
                        int rn = input.nextInt();
                        System.out.print("Floor Number: ");
                        int FL = input.nextInt();
                        System.out.print("Price: ");
                        double p = input.nextDouble();
                        Hotel.addRoom(new room(FL, p, rn, true)); 
                        System.out.println("Room " + rn + " added to the hotel.");
                    } else if (mChoice == 2) {
                        System.out.print("Enter new Overtime Hours: ");
                        int hours = input.nextInt();
                        mgr.setOverTime(hours);
                        System.out.println("Overtime updated.");
                    } else if (mChoice == 3) {
                       mgr.display();
                    }
                }
                break;
            
            case 3:                                            // Employee menu
            	int rchoice=0;
            	while(rchoice!=3) {
            		System.out.println("\n Employee:  "+ emp.getName());
            		System.out.println("1. Update my over time hours: \n 2. View My profile \n 3.Back ");
            		rchoice = input.nextInt();
            		if (rchoice == 1) {
            			System.out.print("Enter the over time hours: ");
            			int hours = input.nextInt();
            			emp.setOverTime(hours);	
            		}
            		else if(rchoice == 2) 
            			emp.display();
            	}
            		break;
            		
            	
            case 4: 
            	System.out.println("Exiting System");
            	break;
            default:
                System.out.println("Invalid choice");
            	}
            
            }
		}
		
	}
	
	
	