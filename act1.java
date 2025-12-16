interface myinterface {
    public void method1();
    public void method2();
}   

public class act1 implements myinterface {
    public void method1() {
        System.out.println("Implementation of method1");
    }

    public void method2() {
        System.out.println("Implementation of method2");
    }

    public static void main(String[] args) {
        act1 obj = new act1();
        obj.method1();
        obj.method2();
    }
}
