package structural.composite;

public class CompositeDemo {
    public static void main(String[] args) {
        Leaf leaf1 = new Leaf("A");
        Leaf leaf2 = new Leaf("B");

        Composite composite = new Composite();
        composite.add(leaf1);
        composite.add(leaf2);

        composite.show();
    }
}
