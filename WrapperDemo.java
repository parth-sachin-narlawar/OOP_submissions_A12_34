public class WrapperDemo {
    public static void main(String[] args) {
        int num = 100;
        Integer obj=num; // Auto-boxing

        int back = obj; // Auto-unboxing

        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.parseInt("123"));
        System.out.println(Integer.toBinaryString(10));
        System.out.println(Double.parseDouble("3.14")); 

        String s = "Hello";
        System.out.println(s.length());
        System.out.println(s.toUpperCase());
        System.out.println(s.substring(0,5));
        System.out.println(s.contains("World"));
    }
}
