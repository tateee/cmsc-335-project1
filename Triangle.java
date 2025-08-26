package cmsc335_project1;

//Triangle class that extends TwoDimensionalShape
class Triangle extends TwoDimensionalShape {
 private double base, height;

//Constructor to initialize base and height of the triangle
 public Triangle(double base, double height) {
     this.base = base;
     this.height = height;
 	}

//Method to calculate the area of the triangle
 public double calculateArea() {
     return 0.5 * base * height;
 	}
}