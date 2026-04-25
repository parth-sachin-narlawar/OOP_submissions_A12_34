class NameStorage {
    private String name1;
    private String name2;

    public NameStorage(String n1, String n2) {
        this.name1 = n1;
        this.name2 = n2;
    }

    public void displayNames() {
        System.out.println("Name 1: " + this.name1);
        System.out.println("Name 2: " + this.name2);
    }

    public static void main(String[] args) {
        NameStorage ns = new NameStorage("Parth", "Aman");
        ns.displayNames();
    }
}
