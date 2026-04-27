class Shape{
    
    public void draw(){
        System.out.println("Shape is drawing");
    }
}

class Circle extends Shape{
    @Override
    public void draw() {
        System.out.println("Circle is drawing.");
    }

    public void area(){
        System.out.println("Circle area calculated.");
    }
}

class Square extends Shape{
    @Override
    public void draw() {
        System.out.println("Square is drawing.");
    }

    public void fill(){
        System.out.println("Square filled.");
    }
}

public class UpcastingAndDowncasting{
    public static void main(String[] args) {
        
        Shape s = new Circle();
        Shape r = new Square();

        s.draw();
        r.draw();

        ((Circle) s).area();
        ((Square) r).fill();
    }
}