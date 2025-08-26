package cmsc335_project1;

//Rectangle class that extends TwoDimensionalShape
class Rectangle extends TwoDimensionalShape {
 private double length, width;

//Constructor to initialize length and width of the rectangle
 public Rectangle(double length, double width) {
     this.length = length;
     this.width = width;
 	}

 //Method to calculate the area of the rectangle
 public double calculateArea() {
     return length * width;
 	}
}