class ComplexNumber{
    int real, imaginary;

    ComplexNumber(int r, int i){
        real=r;
        imaginary=i;    
    }

    void addComplex(int r, int i){
        this.real=this.real+r;
        this.imaginary=this.imaginary+i;

    }

    void display() {
        System.out.println(real + " + " + imaginary + "i");
    }


    public static void main (String[] args){
        ComplexNumber c1 = new ComplexNumber(10,20);
        ComplexNumber c2 = new ComplexNumber(20,30);

        System.out.println("First complex number is: \n");
        c1.display();
        System.out.println("Second complex number is: \n");
        c2.display();
        c1.addComplex(c2.real, c2.imaginary);
        System.out.println("Sum of the complex numbers is:");
        c1.display();

    }
}