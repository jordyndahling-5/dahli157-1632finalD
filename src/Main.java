import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Main {

    public static final double HALF_PI = Math.PI / 2.0;
    public static ArrayList<Point> points;

    public static double getArea(double angle) {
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

    public static double normalizeAngle(double angle) {
        angle %= HALF_PI;
        if (angle < 0) {
            angle += HALF_PI;
        }
        return angle;
    }

    public static double[] findAreas() {
        ArrayList<Double> angles = new ArrayList<>();
        angles.add(0.0);
        angles.add(HALF_PI);

        for (int i = 0; i < points.size(); i++) {
            Point p1 = points.get(i);
            Point p2 = points.get((i+1) % points.size());

            double dx = p2.x - p1.x;
            double dy = p2.y - p1.y;
            double angle = Math.atan2(dy, dx);

            angles.add(normalizeAngle(angle));
        }
        Collections.sort(angles);

        ArrayList<Double> unique = new ArrayList<>();
        for (double angle : angles) {
            if (unique.isEmpty() || Math.abs(angle - unique.get(unique.size() - 1)) > 1e-10) {
                unique.add(angle);
            }
        }
        double minArea = Double.MAX_VALUE;
        double maxArea = 0.0;

        for (int i = 0; i < unique.size() - 1; i++) {
            double low = unique.get(i);
            double high = unique.get(i+1);

            minArea = Math.min(minArea, getArea(low));
            maxArea = Math.max(maxArea, getArea(low));

            minArea = Math.min(minArea, getArea(high));
            maxArea = Math.max(maxArea, getArea(high));

            double mid = (low + high) / 2.0;

            double cos = Math.cos(mid);
            double sin = Math.sin(mid);

            double minP = Double.MAX_VALUE;
            double maxP = -Double.MAX_VALUE;

            double minQ = Double.MAX_VALUE;
            double maxQ = -Double.MAX_VALUE;

            Point minPPoint = null;
            Point maxPPoint = null;
            Point minQPoint = null;
            Point maxQPoint = null;

            for (Point p : points) {
                double projectionP = p.x * cos + p.y * sin;
                double projectionQ = -p.x * sin + p.y * cos;

                if (projectionP < minP) {
                    minP = projectionP;
                    minPPoint = p;
                }
                if (projectionP > maxP) {
                    maxP = projectionP;
                    maxPPoint = p;
                }
                if (projectionQ < minQ) {
                    minQ = projectionQ;
                    minQPoint = p;
                }
                if (projectionQ > maxQ) {
                    maxQ = projectionQ;
                    maxQPoint = p;
                }
            }
            double a = maxPPoint.x = minPPoint.x;
            double b = maxPPoint.y - minPPoint.y;

            double c = maxQPoint.y - minQPoint.y;
            double d = -(maxQPoint.x - minQPoint.x);

            double P = a * c;
            double Q = a * d + b * c;
            double R = b * d;

            double A = R - P;

            if (Math.abs(A) > 1e-12 || Math.abs(Q) > 1e-12) {
                double root = Math.atan2(-Q, A);
                for (int k = -3; k <= 3; k++) {
                    double angle = (root + k * Math.PI) / 2.0;
                    if (angle >= low - 1e10 && angle <= high + 1e-10) {
                        double area = getArea(angle);

                        minArea = Math.min(minArea, area);
                        maxArea = Math.max(maxArea, area);
                    }
                }
            }
        }
        return new double[] {minArea, maxArea};
    }

    public static void main(String[] args) throws FileNotFoundException {
        Scanner input = new Scanner(new File("gift.txt.txt"));

        int giftNum = 1;

        while (true) {
            int n = input.nextInt();
            if (n == 0) {
                break;
            }
            points = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                double x = input.nextDouble();
                double y = input.nextDouble();

                points.add(new Point(x,y));
            }
            double[] areas = findAreas();

            System.out.println("Gift " + giftNum);
            System.out.printf(Locale.US, "Minimum area = %.3f%n", areas[0]);
            System.out.printf(Locale.US, "Maximum area = %.3f%n", areas[1]);
            System.out.println();
            giftNum++;
        }
        input.close();
    }

}
