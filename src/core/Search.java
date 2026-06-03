package core;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Search {
	private List<Manage_hotel_rooms> rooms = new ArrayList<>();
	private List<Reservation> reservations = new ArrayList<>();
	private int reservationcounter = 1;
	public void addSampleRooms() {
		rooms.add(new Manage_hotel_rooms(1, "Standard"));
		rooms.add(new Manage_hotel_rooms(2, "Deluxe"));
		rooms.add(new Manage_hotel_rooms(3, "Suite"));
		rooms.add(new Manage_hotel_rooms(4, "Standard"));
		rooms.add(new Manage_hotel_rooms(5, "Deluxe"));
		rooms.add(new Manage_hotel_rooms(6, "Suite"));
		rooms.add(new Manage_hotel_rooms(7, "Standard"));
		rooms.add(new Manage_hotel_rooms(8, "Deluxe"));
		rooms.add(new Manage_hotel_rooms(9, "Suite"));
		rooms.add(new Manage_hotel_rooms(10, "Standard"));
	}
	private int getPrice(String category) {
		switch(category.toLowerCase()) {
		case "standard": return 3000;
		case "deluxe": return 5000;
		case "suite": return 7000;
		default: return 4000;
		}
	}
	public void searchRooms(String category) {
		boolean found = false;
		System.out.println("Available "+category+" rooms:");
		for(Manage_hotel_rooms r: rooms) {
			if(r.getCategory().equalsIgnoreCase(category) && r.isAvailable()) {
					System.out.println("Room ID: "+r.getRoomId());
					found = true;
				}
			}
		if(!found) {
			System.out.println("No available rooms in category: "+category);
		}
	}
	public void bookRoom(int roomId, String customerName, String checkIn, String checkOut) {
		for(Manage_hotel_rooms r: rooms) {
			if(r.getRoomId()==roomId && r.isAvailable()) {
				Reservation res = new Reservation(reservationcounter++, r, customerName, checkIn, checkOut);
				reservations.add(res);
				r.setAvailable(false);
				System.out.println("Your Booking is successful!! Reservation ID: "+res.getReservationId());
				return;
			}
		}
		System.out.println("Room not available");
	}
	public void cancelReservation(int reservationId, Scanner s) {
		for(Reservation res: reservations) {
			if(res.getReservationId() == reservationId) {
				System.out.print("Are you sure you want to cancel? (yes/no): ");
				String confirm = s.next();
				if(confirm.equalsIgnoreCase("yes")) {
					res.getroom().setAvailable(true);
					reservations.remove(res);
					int refund = (int)(getPrice(res.getroom().getCategory())*0.8);
					System.out.println("Reservation cancelled. Room "+res.getroom().getRoomId()+" is now availble.");
					System.out.println("Refund credited: Rs."+refund);
				}
				else {
					System.out.println("Cancellation aborted.");
				}
				return;
			}
		}
		System.out.println("Reservation not found");
	}
	public void viewReservation(int reservationId) {
		for(Reservation res: reservations) {
			if(res.getReservationId()==reservationId) {
				System.out.println("Reservation ID: " + res.getReservationId());
                System.out.println("Customer: " + res.getCustomerName());
                System.out.println("Room: " + res.getroom().getRoomId() + " (" + res.getroom().getCategory() + ")");
                System.out.println("Dates: " + res.getCheckInDate() + " to " + res.getCheckOutDate());
                System.out.println("Payment: " + (res.isPaymentStatus() ? "Paid" : "Pending"));
                return;
			}
		}
		System.out.println("Reservation not found.");
	}
	public void processPayment(int reservationId, Scanner s) {
		for(Reservation res: reservations) {
			if(res.getReservationId()==reservationId) {
				int amount = getPrice(res.getroom().getCategory());
				System.out.print("Choose payment method (UPI/Credit/Debit): ");
				String method = s.next();
				System.out.println("Amount to be paid: RS."+amount);
				res.setPaymentStatus(true);
				System.out.println("Payment successful for Reservation ID: "+reservationId);
				return;
			}
		}
			System.out.println("Reservation not found.");
		}
		public void runSystem() {
			Scanner s = new Scanner(System.in);
			while(true) {
				System.out.println("\n---- Hotel Reservation System ----");
				System.out.println("1. Search Rooms");
				System.out.println("2. Book Room");
				System.out.println("3. Cancel Reservation");
				System.out.println("4. View Reservation");
				System.out.println("5. Process Payment");
				System.out.println("6. Exit");
				System.out.println("Choose option: ");
				int choice = s.nextInt();
				switch(choice) {
				case 1:
					System.out.print("Enter category (Standard/Deluxe/Suite): ");
					String cat = s.next();
				    searchRooms(cat);
				    break;
				case 2:
					System.out.print("Enter Rom ID: ");
					int roomId = s.nextInt();
					System.out.print("Enter customer Name: ");
				    String name = s.next();
					System.out.print("Enter Check-In Date: ");
					String in = s.next();
					System.out.print("Enter Check-Out Date: ");
					String out = s.next();
					bookRoom(roomId, name, in, out);
					break;
				case 3:
                    System.out.print("Enter Reservation ID: ");
                    int resId = s.nextInt();
                    cancelReservation(resId, s);
                    break;
                case 4:
                    System.out.print("Enter Reservation ID: ");
                    resId = s.nextInt();
                    viewReservation(resId);
                    break;
                case 5:
                    System.out.print("Enter Reservation ID: ");
                    resId = s.nextInt();
                    processPayment(resId,s);
                    break;
                case 6:
                    System.out.println("Exited...");
                    System.out.println("✨ Thanks for visiting our Hotel Reservation System! Come again soon ✨");
                    return;
                default:
                    System.out.println("Invalid choice.");
				}
			}
	}
}
