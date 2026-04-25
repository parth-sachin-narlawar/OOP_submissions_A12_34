class SignalSimple {
    double magnitude;
    double phase;

    SignalSimple(double mag, double ph) {
        magnitude = mag;
        phase = ph;
    }

    // Scale the signal
    void scale(double factor) {
        magnitude = magnitude * factor;
    }

    // Add another signal
    void add(SignalSimple other) {
        magnitude = magnitude + other.magnitude;
    }

    // Display signal
    void display() {
        System.out.println("Magnitude: " + magnitude + ", Phase: " + phase);
    }

    public static void main(String[] args) {
        SignalSimple s1 = new SignalSimple(10.0, 0.5);
        SignalSimple s2 = new SignalSimple(5.0, 0.2);

        System.out.println("Original Signal 1:");
        s1.display();

        System.out.println("\nOriginal Signal 2:");
        s2.display();

        System.out.println("\nAfter scaling Signal 1 by 2:");
        s1.scale(2.0);
        s1.display();

        System.out.println("\nAfter adding Signal 2 to Signal 1:");
        s1.add(s2);
        s1.display();
    }
}
