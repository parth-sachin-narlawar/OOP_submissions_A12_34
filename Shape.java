class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }

    public static void main(String[] args) {
        // Runtime Polymorphism (upcasting)
        Shape s;

        s = new Circle();
        s.draw();  // Circle's draw() called

        s = new Rectangle();
        s.draw();  // Rectangle's draw() called
    }
}