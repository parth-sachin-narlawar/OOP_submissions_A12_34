class Box {
    double length, width, height;

    Box(){
        length = width = height = 1.0;
        System.out.println("Default box created.");
    }

    Box(double l, double w, double h){
        length=l;width=w;height=h;
    }

    Box(Box b){
        length=b.length;
        width=b.width;
        height=b.height;
    }

    double volume(){
        return length*width*height;
    }



    public static void main(String[] args) {
        Box b1 = new Box();
        Box b2 = new Box(2.0, 3.0, 4.0);
        Box b3 = new Box(b2);

        System.out.println("Volume of b1: " + b1.volume());
        System.out.println("Volume of b2: " + b2.volume());
        System.out.println("Volume of b3: " + b3.volume());
    }
}
