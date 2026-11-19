package Day_3;

public class NotificationService {

	public void sedNotification(String _type) {
		System.out.println("NotificationService.sendNotification()");

		if (_type.equalsIgnoreCase("Sms")) {
			sendSMS();
		} else if (_type.equalsIgnoreCase("NotificationService.email")) {
			sendEmail();
		} else {
			sendWhatsapp();
		}
	}

	private void sendSMS() {
		System.out.println("NotificationService.sendSMS()START");
		//biz  logic
		System.out.println("NotificationService.sendSMS()END");
	}

	private void sendEmail() {
		System.out.println("NotificationService.sendEmail()START");
		//biz logic
		System.out.println("NotificationService.sendEmail()END");
	}

	private void sendWhatsapp() {
		System.out.println("NotificationService.sendWHATSAPP()START");
		//biz
		System.out.println("NotificationService.sendWHATSAPP()END");
	}

}
