package cmsc335_project1;

//Abstract class for TwoDimensionalShape
abstract class TwoDimensionalShape extends Shape {
 public TwoDimensionalShape() {
     super(2); // All 2D shapes have 2 dimensions
 	}
 
//Abstract method to calculate the area of the shape
 public abstract double calculateArea();
	}