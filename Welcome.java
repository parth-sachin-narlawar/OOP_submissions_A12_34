public class Welcome {

    public void displayMessage() {
        System.out.println("Welcome to Java Programming");
    }

    public static void main(String[] args) {
        
        Welcome myObject = new Welcome();
        myObject.displayMessage();
    }
}
