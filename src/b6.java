public class b6 {
    static class Shape {
        public double area() {
            return 0;
        }
    }
    static class Circle extends Shape {
        private double radius;
        public Circle(double radius) {
            this.radius = radius;
        }
        public Circle() {
            this.radius = 1;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }
    }
    static class Rectangle extends Shape {
        private double width;
        private double height;
        public Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }
        public Rectangle(double side) {
            this.width = side;
            this.height = side;
        }
        @Override
        public double area() {
            return width * height;
        }
    }
    public static void main(String[] args) {
        Shape[] shapes = new Shape[4];
        shapes[0] = new Circle(3);
        shapes[1] = new Circle();
        shapes[2] = new Rectangle(4, 5);
        shapes[3] = new Rectangle(6);

        double totalArea = 0;
        for (int i = 0; i < shapes.length; i++) {
            totalArea += shapes[i].area();
        }
        System.out.println("Tổng diện tích = " + totalArea);
    }
}
