package cmsc335_project1;

//Circle class that extends TwoDimensionalShape
class Circle extends TwoDimensionalShape {
 private double radius;

//Constructor to initialize the radius of the circle
 public Circle(double radius) {
     this.radius = radius;
 	}

//Method to calculate the area of the circle
 public double calculateArea() {
     return Math.PI * radius * radius;
 	}
}