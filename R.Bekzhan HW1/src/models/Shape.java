package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point p) {
        points.add(p);
    }

    public double calculatePerimeter() {
        double sum = 0;
        for (int i = 0; i < points.size(); i++) {
            Point next = points.get((i + 1) % points.size());
            sum += points.get(i).distance(next);
        }
        return sum;
    }

    public double getAverageSide() {
        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        double max = 0;
        for (int i = 0; i < points.size(); i++) {
            Point next = points.get((i + 1) % points.size());
            double d = points.get(i).distance(next);
            if (d > max) {
                max = d;
            }
        }
        return max;
    }
}
