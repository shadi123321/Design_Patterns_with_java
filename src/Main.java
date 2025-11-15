
import observer.*;
import Strategy.*;
public class Main {
    public static void main(String[] args) {

                                           //////////singleton//////////////////////
        /*
     Singleton single1= Singleton.getInstance();
      single1.printer();
        Singleton single2 =Singleton.getInstance();
single2.printer();
    */
                                          //////////chain of responsibility //////////////////////
        /*
        // ضع أرصدة بحيث لا يكفي كل من البنك وPaypal لمبلغ 259
        Bank bank = new Bank(100.0);       // رصيد البنك 100
        Paypal paypal = new Paypal(200.0); // رصيد باي بال 200
        Bitcoin bitcoin = new Bitcoin(300.0); // رصيد بيتكوين 300

        // ربط السلسلة: Bank -> Paypal -> Bitcoin
        bank.setNext(paypal);
        paypal.setNext(bitcoin);

        double amountToPay = 259.0;

        // محاولة الدفع
        bank.pay(amountToPay);*/

        /*
        -----------------------------------proxy -----------------------------------------------
        Door Mydoor = new ProxyDoor(new WoodDoor());
        System.out.println("\n");
        Mydoor.open("invalid");   // Big no! It ain't possible.
        Mydoor.open("$ecr@t");    // Opening the Lab door
        Mydoor.close();
         --------------------------------------------------------------------------------------
         */
        // إنشاء الموظفين
        /*
        Employee CEO = new Employee("John", "CEO", 30000);
        Employee headSales = new Employee("Robert", "Head Sales", 20000);
        Employee headMarketing = new Employee("Michel", "Head Marketing", 20000);
        Employee salesExecutive1 = new Employee("Richard", "Sales", 10000);
        Employee salesExecutive2 = new Employee("Rob", "Sales", 10000);
        Employee clerk1 = new Employee("Laura", "Marketing", 10000);
        Employee clerk2 = new Employee("Bob", "Marketing", 10000);

        // بناء الهيكل الشجري
        CEO.setSubordinates(headSales);
        CEO.setSubordinates(headMarketing);

        headSales.setSubordinates(salesExecutive1);
        headSales.setSubordinates(salesExecutive2);

        headMarketing.setSubordinates(clerk1);
        headMarketing.setSubordinates(clerk2);
        // طباعة الهيكل
        printEmployeeHierarchy(CEO, 0);
    }
       // دالة مساعدة لطباعة الشجرة مع المسافة البادئة
       private static void printEmployeeHierarchy(Employee emp, int indent) {
           for (int i = 0; i < indent; i++) System.out.print("    "); // مسافة بادئة
           System.out.println(emp);

           for (Employee sub : emp.getSubordinates()) {
               printEmployeeHierarchy(sub, indent + 1);
           }
           */

        /*
        WeatherStation station = new WeatherStation();
        Subscriber phoneDisplay = new PhoneDisplay();
        Subscriber tvDisplay = new TVDisplay();
        station.addSubscriber(phoneDisplay);
        station.addSubscriber(tvDisplay);
        station.setWeather("Sunny ☀️");
        station.setWeather("Rainy 🌧️");
        station.setWeather("Cloudy ☁️");
         */
        ////////////////////////////////////////////Strategy ///////////////////////////////////////////////////////////////////////

        Duck red  = new RedDuck();
        Duck black = new BlackDuck();
        Duck gren = new GreenDuck();
        black.fly();
        black.setFlyBehavior(new FlyWithRocket());
        black.fly();
     }
}

