public class TestPoint3D {
    public static void main(String[] args) {
        /* create a default object & output its coordinates and colour*/
        Point3D defaultPoint = new Point3D();
        System.out.println("\nThe default point is at: ");
        displayPoint(defaultPoint); 

        /* create an object with specified coordinates and colour & output the result */
        Point3D point1 = new Point3D(9.5, 7.1, 12.0, "Blue");
        System.out.println("\nThe point (Point1) to test my constructor with specific coordinates is at: ");
        displayPoint(point1);

        /* test the distance method from current point to another point passed as an argument */
        double distance = defaultPoint.distance(point1);
        System.out.printf("\nThe distance from the default point to Point1 is: %.3f%n", distance);

        /* test the distance method from current point to a specified set of coordinates, 
        I used the same coordinates as object point1 to be sure my calculation was consistent */
        double distance2 = defaultPoint.distance(9.5, 7.1, 12.0);
        System.out.printf("\nThe distance from the default point to a specified point at (9.5, 7.1, 12.0) is: %.3f%n",
         distance2);
        
         /* create an array of 5 points */        
        Point3D[] testPoints = createTestPoints();
        System.out.println("\nFive 3D points that we can run comparisons on:");
            for (Point3D point: testPoints) {
                displayPoint(point);
            }
        
        /* calculate and display the max distance between any two points and show their coordinates */
        max(testPoints);
        /* calculate and display the min distance between any two points and show their coordinates */
        min(testPoints);
    }
    /*Method to Display a points coordinates */
    public static void displayPoint(Point3D point) {
        System.out.printf("Point coordinates and colour: x = %.3f, y = %.3f, z = %.3f, colour = %s%n",
        point.getX(), point.getY(), point.getZ(), point.getColour());
    }
    /*Method to Create array of 5 Point3D objects with random coordinates */
    public static Point3D[] createTestPoints() {    
    Point3D[] testPoints = new Point3D[5] ;
    for (int i = 0; i < testPoints.length; i++) {
        testPoints[i] = new Point3D((Math.random() * 100), (Math.random() * 100), (Math.random() * 100), "Red");
    } return testPoints;
    }
    /* Method to find the maximum distance between points in an array of points, 
    and display the two points that are furthest from ech other */
    public static void max(Point3D[] points) {
        double max = 0;
        double distance;
        Point3D furthestPoint1 = null;
        Point3D furthestPoint2 = null;
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                distance = points[i].distance(points[j]);
                if (distance > max) {
                max = distance;
                furthestPoint1 = points[i];
                furthestPoint2 = points[j]; 
                }
            }
        }
        System.out.printf("\nThe Maximum distance between any two points in my Array is: %.3f", max);
        System.out.println("\n\nThe Maximum distance occurs between the point at:");
        displayPoint(furthestPoint1);
        System.out.println("and point at: ");
        displayPoint(furthestPoint2);
    }    
        /* Method to find the minimum distance between points in an array of points, 
    and display the two points that are closest to each other */
    public static void min(Point3D[] points) {
        double min = points[0].distance(points[1]);
        double distance;
        Point3D closestPoint1 = null;
        Point3D closestPoint2 = null;
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                distance = points[i].distance(points[j]);
                if (distance < min) {
                min = distance;
                closestPoint1 = points[i];
                closestPoint2 = points[j]; 
                }
            }
        }
        System.out.printf("\nThe Minimum distance between any two points in my Array is: %.3f", min);
        System.out.println("\n\nThe Minimum distance occurs between the point at:");
        displayPoint(closestPoint1);
        System.out.println("and point at: ");
        displayPoint(closestPoint2);
    }
}
