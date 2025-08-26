package cmsc335_project1;

//Cone class that extends ThreeDimensionalShape
class Cone extends ThreeDimensionalShape {
 private double radius, height;

//Constructor to initialize radius and height of the cone
 public Cone(double radius, double height) {
     this.radius = radius;
     this.height = height;
 	}

//Method to calculate the volume of the cone
 public double calculateVolume() {
     return (1.0 / 3.0) * Math.PI * Math.pow(radius, 2) * height;
 	}
}