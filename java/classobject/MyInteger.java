public class MyInteger {
    private int i;

    MyInteger() { // No-argument constructor
    }

    MyInteger(int i) { // Parameterized constructor
        this.i = i;
    }

    MyInteger add(MyInteger x) {
        MyInteger sum = new MyInteger();
        sum.i = i + x.i;
        return sum;
    }

    void set(int i) {
        this.i = i;
    }

    int get() {
        return i;
    }

    public static void main(String[] args) {
        MyInteger a = new MyInteger(10);
        MyInteger b = new MyInteger(20);
        MyInteger c = new MyInteger();

        c = a.add(b);

        System.out.print("The sum is " + c.get() + ".");
    }
}
