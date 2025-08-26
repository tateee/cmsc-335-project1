package cmsc335_project1;

//Cube class that extends ThreeDimensionalShape
class Cube extends ThreeDimensionalShape {
 private double side;

 //Constructor to initialize the length of the side of the cube
 public Cube(double side) {
     this.side = side;
 	}

 //Method to calculate the volume of the cube
 public double calculateVolume() {
     return Math.pow(side, 3);
 	}
}