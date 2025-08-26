package cmsc335_project1;

//Square class that extends TwoDimensionalShape
class Square extends TwoDimensionalShape {
 private double side;

//Constructor to initialize the length of the side of the square
 public Square(double side) {
     this.side = side;
 	}

//Method to calculate the area of the square
 public double calculateArea() {
     return side * side;
 	}
}