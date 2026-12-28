# dcit201-assignment1-java--22472458-
Stephanie Esinam Glante -- 22472458
https://github.com/Eseanie/dcit201-assignment1-java-22472458


QUESTION1
There is no setBalance in the MomoWallet file because the balance only changes through controlled methods, like deposit and withdrawal which can reject amounts that are invalid.
There is no gePin also because the PIN is a secret attribute, the class only checks whether the PIN which is entered is correct or not

QUESTION2
getRegistrationNumber is declared final in the parent class, so it cannot be overriden by Taxi. this stops subclasses from changing the identification of the vehicle class.

QUESTION3
compile-time Polymorphism is method overloading, the compiler picks the method from the argument list. Run-time polymorphism is method overriding. therefore an Employee[] element that holds a subclass object runs that subclass's version and prints the correct role.

QUESTION4
new Notification(...) fails because Notification is abstract, meaning it is an incomplete base class. it is an abstract class because all notifications are a kind of Notification and share fields and code. Schedulable is an interface because it describes an ability that only some classes need.

// A Copy of my code
SMS to 0241234567 scheduled for 2026-12-31 09:00
Email to ama.mensah@school.edu.gh scheduled for 2026-12-31 09:00
SMS to 0551234567 scheduled for 2026-12-31 09:00
[main ca62498] Q4: move notification classes into Q4
 7 files changed, 0 insertions(+), 0 deletions(-)
 rename EmailNotification.java => Q4/EmailNotification.java (100%)
 rename Notification.java => Q4/Notification.java (100%)
 rename NotificationService.java => Q4/NotificationService.java (100%)
 rename NotificationTest.java => Q4/NotificationTest.java (100%)
 rename PushNotification.java => Q4/PushNotification.java (100%)

 STAFF
SY2295  Stephanie Yaa  SalariedGHS 5000.00
KA95  Kojo Antwi  HourlyGHS 500.00
SE2395  Stella Edinburgh  CommissionGHS 9500.00
LY9582  Lydia Sackey  InternGHS 1200.00

 Descriptions
Stephanie Yaa its a fixed amount.
Kojo Antwi Worked 10.0 hours
Stella Edinburgh Sold GHC 20000.00
Lydia Sackey its a fixed amount.

Bonuses
Stephanie Yaa: 10% bonus = GHS 500.00, 15% bonus = GHS 750.00
Kojo Antwi: 10% bonus = GHS 50.00, 15% bonus = GHS 75.00
Stella Edinburgh: 10% bonus = GHS 950.00, 15% bonus = GHS 1425.00
Lydia Sackey: 10% bonus = GHS 120.00, 15% bonus = GHS 180.00

Total payroll: GHS 16200.00
[main a560504] Q3: move Employee hierarchy and Payroll into Q3
 6 files changed, 0 insertions(+), 0 deletions(-)
 rename CommissionEmployee.java => Q3/CommissionEmployee.java (100%)
 rename Employee.java => Q3/Employee.java (100%)
 rename HourlyEmployee.java => Q3/HourlyEmployee.java (100%)
 rename Intern.java => Q3/Intern.java (100%)
 rename Payroll.java => Q3/Payroll.java (100%)
 rename PayrollTest.java => Q3/PayrollTest.java (100%)

 REGISTRATION: GT-2995-09 Capacity: 20
Fare for 20.0km: GHS40.00

REGISTRATION: FA-3361-12 Capacity: 12Route:  Legon - Achimota
Fare for 20.0km: GHS18.00

REGISTRATION: GT- 7639-15 Capacity: 4 A/C: yes
Fare for 20.0km: GHS42.00

REGISTRATION: GR-5928 Capacity: 45 | Company: STC
Fare for 20.0km: GHS55.00

REGISTRATION: GT-55545 Capacity: 30 | Company: STCWiFi:yes
Fare for 20.0km: GHS75.00

//How to run my code

I runned my code using javac *.java in the terminal in VS Code

AI was very useful to me when i got errors and when some of my codes got underlined red. I gave my code along side the error message and ask the AI bot to identify the problem and help me through the solution. It also came in very hand when it got to the repositories and working around github giving me guidelines and showing where to find certain icons. the AI bot I used was Claude which was really helpful. 
