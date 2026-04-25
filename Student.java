public class Student {
    String name;
    int rollno;
    Student (String name, int rollno) {
        this.name = name;
        this.rollno = rollno;
    }
     public void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Roll No: " + rollno);
    }

    public static void main(String[] args) {
        Student student1 = new Student("ABC", 12);
        student1.display();   
    }
}

