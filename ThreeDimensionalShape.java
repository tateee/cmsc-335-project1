package cmsc335_project1;

//Abstract class for ThreeDimensionalShape
abstract class ThreeDimensionalShape extends Shape {
 public ThreeDimensionalShape() {
     super(3); // All 3D shapes have 3 dimensions
 	}

//Abstract method to calculate the volume of the shape
 public abstract double calculateVolume();
	}