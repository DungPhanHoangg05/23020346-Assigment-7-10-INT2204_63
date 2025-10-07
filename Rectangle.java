public class Rectangle extends Shape{
    protected double width;
    protected double height;

    public Rectangle(Point centerPoint, double width, double height) {
        super(centerPoint);
        this.width = width;
        this.height = height;
    }

    @Override
    public String toString() {
        return "Hình chữ nhật: " + super.toString() +
                ", chiều rộng: " + width +
                ", chiều cao: " + height + ".";
    }
}
