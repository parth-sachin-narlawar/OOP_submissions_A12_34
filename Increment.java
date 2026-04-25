public class Increment {
    private int number;

    public Increment(int initialNumber) {
        this.number = initialNumber;
    }

    public void incrementAndDisplay() {
        number++;
        System.out.println(number);
    }

    public static void main(String[] args) {
        Increment myNumber = new Increment(10);
        myNumber.incrementAndDisplay();

        Increment anotherNumber = new Increment(20);
        anotherNumber.incrementAndDisplay();
    }
}
 
    

