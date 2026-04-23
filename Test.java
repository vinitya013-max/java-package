package mypack;

public class Test {
    public void show() {
        System.out.println("Hello from package");
    }

    public static void main(String[] args) {
        Test t = new Test();
        t.show();
    }
}