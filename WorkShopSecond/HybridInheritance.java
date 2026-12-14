package WorkShopSecond;

interface Flyable {
    void fly();
}
class Bird implements Flyable {
    @Override
    public void fly() { System.out.println("Bird is flying"); }
}
class Creature {
    void eat() { System.out.println("Creature is eating"); }
}
class Eagle extends Creature implements Flyable {
    @Override
    public void fly() { System.out.println("Eagle is flying high"); }
}
public class HybridInheritance {
    public static void main(String[] args) {
        Eagle eagle = new Eagle();
        eagle.eat();
        eagle.fly();
    }
}