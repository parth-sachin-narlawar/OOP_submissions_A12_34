class Display{
    void show(int x){
        System.out.println("int: "+x);
    }

    void show(String s){
        System.out.println("String: "+s);
    }

    void show(int x, String s){
        System.out.println(x + "=" + s);
    }

    void show(String s, int x){
        System.out.println(s + "=" + x);
    }

    public static void main(String[] args) {
        Display d = new Display();
        d.show(10);
        d.show("Hello");
        d.show(20, "World");
        d.show("Java", 30);
    }
}
