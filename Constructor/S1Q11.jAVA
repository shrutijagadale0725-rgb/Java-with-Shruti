class Box {
    double l, w, h;

    Box() {                         // default
        l = w = h = 1;
    }

    Box(double l, double w, double h) {   // parameterized
        this.l = l;
        this.w = w;
        this.h = h;
    }

    Box(Box b) {                    // copy
        l = b.l;
        w = b.w;
        h = b.h;
    }

    double volume() {
        return l * w * h;
    }
}

public class S1Q11 {
    public static void main(String[] args) {
        Box b1 = new Box();
        Box b2 = new Box(2, 3, 4);
        Box b3 = new Box(b2);
        System.out.println("b1 volume: " + b1.volume());
        System.out.println("b2 volume: " + b2.volume());
        System.out.println("b3 volume: " + b3.volume());
    }
}