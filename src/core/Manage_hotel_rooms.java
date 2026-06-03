package core;

public class Manage_hotel_rooms {
	private int roomId;
	private String category;
	private boolean isAvailable;
	public Manage_hotel_rooms(int id, String category) {
		this.roomId = id;
		this.category = category;
		this.isAvailable = true;
	}
	public int getRoomId() {
		return roomId;
	}
	public String getCategory() {
		return category;
	}
	public boolean isAvailable() {
		return isAvailable;
	}
	public void setAvailable(boolean available) {
		this.isAvailable = available;
	}

}
