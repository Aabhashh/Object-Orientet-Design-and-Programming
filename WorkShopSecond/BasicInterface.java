package WorkShopSecond;

interface Drivable {
    void run();
}
class Sedan implements Drivable {
    @Override
    public void run() { System.out.println("Sedan is running."); }
}
public class BasicInterface {
    public static void main(String[] args) {
        Sedan sedan = new Sedan();
        sedan.run();
    }
}