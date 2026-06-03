package Application;
import core.Search;
public class Hotel_Reservation_System_Application {
	public static void main(String[] args) {
		Search hotel = new Search();
		hotel.addSampleRooms();
		hotel.runSystem();
	}
}
