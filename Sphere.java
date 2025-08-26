package cmsc335_project1;

//Sphere class that extends ThreeDimensionalShape
class Sphere extends ThreeDimensionalShape {
 private double radius;

//Constructor to initialize the radius of the sphere
 public Sphere(double radius) {
     this.radius = radius;
 	}

//Method to calculate the volume of the sphere
 public double calculateVolume() {
     return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
 	}
}