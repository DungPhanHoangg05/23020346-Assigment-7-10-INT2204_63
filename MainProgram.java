import java.util.ArrayList;
import java.util.List;

public class MainProgram {
    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();

        shapes.add(new Rectangle(new Point(1, 2), 3, 4));
        shapes.add(new Square(new Point(0, 0), 10));
        shapes.add(new Circle(new Point(5, 5), 2));

        System.out.println("Số lượng hình: " + Shape.getCount());

        System.out.println("Danh sách chi tiết: ");
        for (Shape s : shapes) {
            System.out.println(s);
        }

        System.out.println("Danh sách tâm: ");
        for (Shape s : shapes) {
            System.out.println(s.getCenterPoint());
        }
    }
}
