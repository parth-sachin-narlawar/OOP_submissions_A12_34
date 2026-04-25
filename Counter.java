class Counter {
    static int count = 0;   // shared by ALL objects
    int id;                  // unique per object

    Counter() {
        count++;       // increments shared counter
        id = count;
    }

    static void showCount() {  // static method
        System.out.println("Total: " + count);
    }

    void showId() {           // instance method
        System.out.println("ID: " + id);
    }

    public static void main(String[] args) {
        Counter a = new Counter();
        Counter b = new Counter();
        Counter c = new Counter();

        Counter.showCount(); // Total: 3 (call on class)
        a.showId();          // ID: 1
        b.showId();          // ID: 2
    }
}