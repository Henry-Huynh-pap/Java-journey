abstract class Shape{
    String name;

    Shape(String name){
        this.name = name;
    }

    abstract double area();

    void show(){
        System.out.println(name + " has a area " + area());
    }
}

class Circle extends Shape{

    double r;

    Circle(double r){
        super("Circle");
        this.r = r;
    }

    @Override
    double area() {
        return Math.PI * r * r;
    }
}

class Rectangle extends Shape{

    double w, h;

    Rectangle(double w, double h){
        super("Rectangle");
        this.w = w;
        this.h = h;
    }

    @Override
    double area() {
        return w*h;
    }
}

class Main{
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(2), new Rectangle(3,4)};

        for(Shape s : shapes){
            s.show();
        }
    }
}