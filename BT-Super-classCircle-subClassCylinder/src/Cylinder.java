public class Cylinder extends Circle {
    public double height = 3.0;

    public Cylinder() {
        super();
    }

    public Cylinder(double radius, String color, double height) {
        super(radius, color);
        this.height = height;
    }

    public double getHeight() {
        return this.height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getVolume() {
        return super.getArea() * this.height;
    }

    @Override
    public String toString() {
        return "Bán kính hình trụ là: "
                + this.radius
                + "Chiều cao "
                + this.height
                + "Màu sắc "
                + this.color;
    }
}
