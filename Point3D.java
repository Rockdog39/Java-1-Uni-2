public class Point3D {
    private double x;
    private double y;
    private double z;
    private String colour;

    public Point3D() {
        x = 0;
        y = 0;
        z = 0;
        colour = "Red";
    }

    public Point3D(double x, double y, double z, String colour) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.colour = colour;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public String getColour() {
        return colour;
    }

    public double distance(Point3D point) {
        return distance(point.x, point.y, point.z);
    }

    public double distance(double x, double y, double z) {
        double disX = this.x - x;
        double disY = this.y - y;
        double disZ = this.z - z;
        return Math.sqrt(disX * disX + disY * disY + disZ * disZ);
    }
}
