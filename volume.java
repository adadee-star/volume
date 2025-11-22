// Abstract class demonstrating encapsulation for geometric shapes
abstract class GeometricShape {
    protected String shapeName;

    // Constructor
    public GeometricShape(String shapeName) {
        this.shapeName = shapeName;
    }

    // Abstract method for calculating volume
    abstract double calculateVolume();

    // Method to display shape information
    public void displayInfo() {
        System.out.println("Shape: " + shapeName);
        System.out.println("Volume: " + String.format("%.2f", calculateVolume()) + " cubic units");
    }
}

// Sphere class
class Sphere extends GeometricShape {
    private double radius;

    // Constructor
    public Sphere(double radius) {
        super("Sphere");
        setRadius(radius);
    }

    // Getter for radius
    public double getRadius() {
        return radius;
    }

    // Setter for radius with validation
    public void setRadius(double radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            System.out.println("Error: Radius must be positive. Setting to default 1.0");
            this.radius = 1.0;
        }
    }

    // Calculate volume: V = (4/3) * π * r³
    @Override
    double calculateVolume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }
}

// Cube class
class Cube extends GeometricShape {
    private double side;

    // Constructor
    public Cube(double side) {
        super("Cube");
        setSide(side);
    }

    // Getter for side
    public double getSide() {
        return side;
    }

    // Setter for side with validation
    public void setSide(double side) {
        if (side > 0) {
            this.side = side;
        } else {
            System.out.println("Error: Side length must be positive. Setting to default 1.0");
            this.side = 1.0;
        }
    }

    // Calculate volume: V = s³
    @Override
    double calculateVolume() {
        return Math.pow(side, 3);
    }
}

// Cylinder class
class Cylinder extends GeometricShape {
    private double radius;
    private double height;

    // Constructor
    public Cylinder(double radius, double height) {
        super("Cylinder");
        setRadius(radius);
        setHeight(height);
    }

    // Getter for radius
    public double getRadius() {
        return radius;
    }

    // Setter for radius with validation
    public void setRadius(double radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            System.out.println("Error: Radius must be positive. Setting to default 1.0");
            this.radius = 1.0;
        }
    }

    // Getter for height
    public double getHeight() {
        return height;
    }

    // Setter for height with validation
    public void setHeight(double height) {
        if (height > 0) {
            this.height = height;
        } else {
            System.out.println("Error: Height must be positive. Setting to default 1.0");
            this.height = 1.0;
        }
    }

    // Calculate volume: V = π * r² * h
    @Override
    double calculateVolume() {
        return Math.PI * Math.pow(radius, 2) * height;
    }
}

// Cone class
class Cone extends GeometricShape {
    private double radius;
    private double height;

    // Constructor
    public Cone(double radius, double height) {
        super("Cone");
        setRadius(radius);
        setHeight(height);
    }

    // Getter for radius
    public double getRadius() {
        return radius;
    }

    // Setter for radius with validation
    public void setRadius(double radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            System.out.println("Error: Radius must be positive. Setting to default 1.0");
            this.radius = 1.0;
        }
    }

    // Getter for height
    public double getHeight() {
        return height;
    }

    // Setter for height with validation
    public void setHeight(double height) {
        if (height > 0) {
            this.height = height;
        } else {
            System.out.println("Error: Height must be positive. Setting to default 1.0");
            this.height = 1.0;
        }
    }

    // Calculate volume: V = (1/3) * π * r² * h
    @Override
    double calculateVolume() {
        return (1.0 / 3.0) * Math.PI * Math.pow(radius, 2) * height;
    }
}

// Rectangular Prism (Box) class
class RectangularPrism extends GeometricShape {
    private double length;
    private double width;
    private double height;

    // Constructor
    public RectangularPrism(double length, double width, double height) {
        super("Rectangular Prism");
        setLength(length);
        setWidth(width);
        setHeight(height);
    }

    // Getters
    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    // Setters with validation
    public void setLength(double length) {
        if (length > 0) {
            this.length = length;
        } else {
            System.out.println("Error: Length must be positive. Setting to default 1.0");
            this.length = 1.0;
        }
    }

    public void setWidth(double width) {
        if (width > 0) {
            this.width = width;
        } else {
            System.out.println("Error: Width must be positive. Setting to default 1.0");
            this.width = 1.0;
        }
    }

    public void setHeight(double height) {
        if (height > 0) {
            this.height = height;
        } else {
            System.out.println("Error: Height must be positive. Setting to default 1.0");
            this.height = 1.0;
        }
    }

    // Calculate volume: V = length * width * height
    @Override
    double calculateVolume() {
        return length * width * height;
    }
}

// Main class to demonstrate the program
public class volume {
    public static void main(String[] args) {
        System.out.println("===== Volume Calculator using Encapsulation =====\n");

        // Create instances of different geometric shapes
        Sphere sphere = new Sphere(5.0);
        Cube cube = new Cube(4.0);
        Cylinder cylinder = new Cylinder(3.0, 10.0);
        Cone cone = new Cone(2.5, 8.0);
        RectangularPrism box = new RectangularPrism(5.0, 4.0, 3.0);

        // Array to store all shapes
        GeometricShape[] shapes = { sphere, cube, cylinder, cone, box };

        // Display information for each shape
        for (GeometricShape shape : shapes) {
            shape.displayInfo();
            System.out.println();
        }

        // Demonstrate encapsulation with getters and setters
        System.out.println("===== Demonstrating Encapsulation =====\n");

        System.out.println("Original Sphere radius: " + sphere.getRadius());
        sphere.setRadius(7.0);
        System.out.println("Updated Sphere radius: " + sphere.getRadius());
        System.out.println("New Sphere volume: " + String.format("%.2f", sphere.calculateVolume()));
        System.out.println();

        System.out.println("Original Cube side: " + cube.getSide());
        cube.setSide(6.0);
        System.out.println("Updated Cube side: " + cube.getSide());
        System.out.println("New Cube volume: " + String.format("%.2f", cube.calculateVolume()));
        System.out.println();

        System.out.println(
                "Original Cylinder dimensions - Radius: " + cylinder.getRadius() + ", Height: " + cylinder.getHeight());
        cylinder.setRadius(4.0);
        cylinder.setHeight(12.0);
        System.out.println(
                "Updated Cylinder dimensions - Radius: " + cylinder.getRadius() + ", Height: " + cylinder.getHeight());
        System.out.println("New Cylinder volume: " + String.format("%.2f", cylinder.calculateVolume()));
        System.out.println();

        // Test input validation with invalid values
        System.out.println("===== Testing Input Validation =====\n");
        Sphere invalidSphere = new Sphere(-5.0); // Will be set to 1.0
        System.out
                .println("Sphere volume with invalid input: " + String.format("%.2f", invalidSphere.calculateVolume()));
    }
}
