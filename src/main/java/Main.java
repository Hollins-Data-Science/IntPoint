public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        // Create a point
        IntPoint point = new IntPoint(4, 5);
        System.out.println(point);
        point.scale(3, 2);
        System.out.println(point);
    }
}