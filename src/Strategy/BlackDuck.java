package Strategy;

public class BlackDuck extends Duck {

    public BlackDuck() {
        this.name = "rubber duck";
        this.flyBehavior = new FlyNoWay();
    }
}
