// Name: Desmond Akordor Brain Acquah | ID: 22442634 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Reminder: the DCIT 201 lab has moved to a new room. ".repeat(4);

        service.add(new SmsNotification("0241234567", "Class starts at 8am"));
        service.add(new SmsNotification("0559876543", longMessage));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your results are now available on the portal"));
        service.add(new PushNotification("tok_abc123456", "Assignment due soon"));
        service.add(new SmsNotification("12345", "This one should fail"));
        service.add(new EmailNotification("student.ug.edu", "No @ sign"));
        service.add(new PushNotification("tok_1", "Token too short"));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 09:00");
    }
}
