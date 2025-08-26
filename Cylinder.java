package cmsc335_project1;

//Cylinder class that extends ThreeDimensionalShape
class Cylinder extends ThreeDimensionalShape {
 private double radius, height;

 // Constructor to initialize radius and height of the cylinder
 public Cylinder(double radius, double height) {
     this.radius = radius;
     this.height = height;
 	}

//Method to calculate the volume of the cylinder
 public double calculateVolume() {
     return Math.PI * Math.pow(radius, 2) * height;
 	}
}