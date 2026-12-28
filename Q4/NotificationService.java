import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        if (notification != null) {
            notifications.add(notification);
        }
    }

    // Prints each result and returns the total cost of the valid notifications
    public double sendAll() {
        double total = 0.0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total += n.getCost();
            }
        }
        return total;
    }

    // Schedules only the valid notifications that are Schedulable
    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable) {
                Schedulable s = (Schedulable) n;
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}