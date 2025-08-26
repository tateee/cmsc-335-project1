package cmsc335_project1;

//Abstract class Shape
abstract class Shape {
 protected int numberOfDimensions;

//Constructor to initialize the number of dimensions
 public Shape(int numberOfDimensions) {
     this.numberOfDimensions = numberOfDimensions;
 	}

//Getter for number of dimensions
 public int getNumberOfDimensions() {
     return numberOfDimensions;
 	}
}