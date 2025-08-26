package cmsc335_project1;

//Torus class that extends ThreeDimensionalShape
class Torus extends ThreeDimensionalShape {
 private double majorRadius, minorRadius;

//Constructor to initialize major and minor radii of the torus
 public Torus(double majorRadius, double minorRadius) {
     this.majorRadius = majorRadius;
     this.minorRadius = minorRadius;
 	}

//Method to calculate the volume of the torus
 public double calculateVolume() {
     return (2 * Math.PI * minorRadius) * (2 * Math.PI * majorRadius);
 	}
}