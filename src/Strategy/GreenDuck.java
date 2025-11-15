package Strategy;

public class GreenDuck extends Duck {

    public GreenDuck() {
        this.name = "green head duck";
        this.flyBehavior = new FlyWithRocket();
    }
}
