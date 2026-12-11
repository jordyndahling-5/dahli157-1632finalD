import java.util.*;

public class Main {

    public final double HALF_PI = Math.PI / 2.0;
    public ArrayList<Point> points;

    public double getArea(double angle) {
        double cos = Math.cos(angle);
        double sin = Math.sin(angle);
        double minP = Double.MAX_VALUE;
        double maxP = -Double.MAX_VALUE;
        double minQ = Double.MAX_VALUE;
        double maxQ = -Double.MAX_VALUE;

        for (Point p : points) {
            double projectionP = p.x * cos + p.y * sin;
            double projectionQ = -p.x * sin + p.y * cos;
            minP = Math.min(minP, projectionP);
            maxP = Math.max(maxP, projectionP);
            minQ = Math.min(minQ, projectionQ);
            maxQ = Math.max(maxQ, projectionQ);
        }
        double width = maxP - minP;
        double height = maxQ - minQ;

        return width * height;
    }

    public double normalizeAngle(double angle) {
        angle %= HALF_PI;
        if (angle < 0) {
            angle += HALF_PI;
        }
        return angle;
    }

    public double[] findAreas() {

    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

    }

}
