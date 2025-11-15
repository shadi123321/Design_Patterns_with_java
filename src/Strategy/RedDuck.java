package Strategy;

public class RedDuck extends Duck {

    public RedDuck() {
        this.name = "red   duck";
        this.flyBehavior = new FlyWithWings();
    }
}
