package Day_3;

public class Driver {
	public static void main(String[] args) {
		NotificationService NotificationService = new NotificationService();
		
		NotificationService.sedNotification("sms");
		NotificationService.sedNotification("email");
		NotificationService.sedNotification("SEND WHATAPP");

	}
}
