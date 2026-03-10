package Module04;

public class GarbageDemo {
    @Override
    protected void finalize() throws Throwable {
        System.out.println("Garbage collected!");
        super.finalize();
    }

    public static void main(String[] args) {
        GarbageDemo obj1 = new GarbageDemo();
        GarbageDemo obj2 = new GarbageDemo();

        obj1 = null;
        obj2 = null;

        System.gc();
    }
}
