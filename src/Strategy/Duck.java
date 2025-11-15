package Strategy;

public abstract class Duck {

    protected String name = "";
    protected FlyBehavior flyBehavior;

    public void fly() {
        flyBehavior.fly();
    }

    public void setFlyBehavior(FlyBehavior newFlyBehavior) {
        this.flyBehavior = newFlyBehavior;
    }

    public void quack() {
        System.out.println(name + " is quacking");
    }
}
