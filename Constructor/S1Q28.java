class Rectangle {
    int length, width;

    Rectangle() {
        length = 1;
        width = 1;
    }

    Rectangle(int length, int width) {     // this reference
        this.length = length;
        this.width = width;
    }
    Rectangle(int side){
        this(side, side);
    }

    int area() {
        return length * width;
    }
}

public class S1Q28 {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(4, 5);
        Rectangle r3 = new Rectangle(6);
        System.out.println("r1 area: " + r1.area());
        System.out.println("r2 area: " + r2.area());
        System.out.println("r3 area: " + r3.area());
    }
}