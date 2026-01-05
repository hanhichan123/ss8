package ss8_3;

public class Main {
    public static void main(String[] args) {
        // Tạo đối tượng
        Circle circle = new Circle(5);
        Rectangle rectangle = new Rectangle(5,6);
        Square square = new Square(6,7);

        circle.setColor("Red");
        rectangle.setColor("Blue");
        square.setColor("Green");

        // in ra màu sắc
        System.out.println("Circle color: " + circle.getColor());
        System.out.println("Rectangle color: " + rectangle.getColor());
        System.out.println("Square color: " + square.getColor());
    }
}
