package WorkShopSecond;

interface Swimable { void swim(); }
interface Flyer { void fly(); }
class Duck implements Swimable, Flyer {
    @Override
    public void swim() { System.out.println("Duck is swimming"); }
    @Override
    public void fly() { System.out.println("Duck is flying"); }
}
public class MultipleInterfaces {
    public static void main(String[] args) {
        Duck duck = new Duck();
        duck.swim();
        duck.fly();
    }
}