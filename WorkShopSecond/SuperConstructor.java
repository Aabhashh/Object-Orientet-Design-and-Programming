package WorkShopSecond;


class Organism {
    Organism() { System.out.println("Organism created"); }
}
class Puppy extends Organism {
    Puppy() {
        super();
        System.out.println("Puppy created");
    }
}
public class SuperConstructor {
    public static void main(String[] args) {
        Puppy dog = new Puppy();
    }
}