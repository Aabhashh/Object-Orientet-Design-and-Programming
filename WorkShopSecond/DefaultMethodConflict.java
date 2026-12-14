package WorkShopSecond;

interface A {
    default void show() { System.out.println("interface A"); }
}
interface B {
    default void show() { System.out.println("interface B"); }
}
class C implements A, B {
    @Override
    public void show() {
        A.super.show();
        B.super.show();
    }
}
public class DefaultMethodConflict {
    public static void main(String[] args) {
        C obj = new C();
        obj.show();
    }
}