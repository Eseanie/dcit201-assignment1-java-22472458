public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();


         // A message of 217 characters, which needs 2 SMS parts (160 + 57)
        String longMessage = "Dear students, the end of semester examinations begins on Monday. "
                + "Please check the timetable on your department notice board and on the university of Ghana portal (STL). "
                + "Bring your student ID card to every paper. Late arrivals will not be admitted.";

        // One of each type
        service.add(new SmsNotification("0241234567", "Lectures resume on Monday at 8am."));
        service.add(new EmailNotification("ama.mensah@school.edu.gh", "Your results are now available."));
        service.add(new PushNotification("tok_9f8e7d6c5b4a", "Library closes early today."));

        // SMS longer than 160 characters
        service.add(new SmsNotification("0551234567", longMessage));

        // Invalid recipients, one of each type
        service.add(new SmsNotification("241234567", "This number is missing its leading 0."));
        service.add(new EmailNotification("kofi.school.edu.gh", "This address has no @."));
        service.add(new PushNotification("tok_short", "This token is too short."));

        System.out.println("Length of the long message: " + longMessage.length() + " characters");
        System.out.println();

        System.out.println("=== sendAll ===");
        double total = service.sendAll();
        System.out.println();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        System.out.println();
        System.out.println("=== scheduleAll ===");
        service.scheduleAll("2026-12-31 09:00");
    }
}
    

