package core;

public class Reservation {
	private int reservationId;
	private Manage_hotel_rooms room;
	private String customerName;
	private String checkInDate;
	private String checkOutDate;
	private boolean paymentStatus;
	public Reservation(int id, Manage_hotel_rooms room, String customerName, String checkIn, String checkOut) {
		this.reservationId = id;
		this.room = room;
		this.customerName = customerName;
		this.checkInDate = checkIn;
		this.checkOutDate = checkOut;
		this.paymentStatus = false;
	}
	public int getReservationId() {
		return reservationId;
	}
	public Manage_hotel_rooms getroom() {
		return room;
	}
	public String getCustomerName() {
		return customerName;
	}
	public String getCheckInDate() {
		return checkInDate;
	}
	public String getCheckOutDate() {
		return checkOutDate;
	}
	public boolean isPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(boolean status) {
		this.paymentStatus = status;
	}

}
