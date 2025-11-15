package observer;

/**
 * PhoneDisplay هو أحد المراقبين (Subscribers)
 * يقوم بعرض التحديثات على شاشة الهاتف.
 */
public class PhoneDisplay implements Subscriber {
    private String weather;

    @Override
    public void update(String weather) {
        this.weather = weather;
        display();
    }

    private void display() {
        System.out.println("📱 Phone Display: Weather updated → " + weather);
    }
}