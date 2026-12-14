package WorkShopSecond;

class Machine {
    void start() { System.out.println("Machine started."); }
}
class Truck extends Machine {
    @Override
    void start() {
        super.start();
        System.out.println("Truck started.");
    }
}
public class SuperMethod {
    public static void main(String[] args) {
        Truck truck = new Truck();
        truck.start();
    }
}