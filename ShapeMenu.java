package cmsc335_project1;

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


/**
 * File Name: ShapeMenu.java
 * 03-25-2025
 * Tate Prodigalidad
 * Purpose: This program defines an inheritance hierarchy for various 2D and 3D shapes such as circles and spheres
 *          It calculates areas and volumes based on the user's input.
 */


//Menu-driven program
public class ShapeMenu {
 public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
     int choice;

     do {
         System.out.println("1. Circle");
         System.out.println("2. Triangle");
         System.out.println("3. Square");
         System.out.println("4. Rectangle");
         System.out.println("5. Sphere");
         System.out.println("6. Cube");
         System.out.println("7. Cone");
         System.out.println("8. Cylinder");
         System.out.println("9. Torus");
         System.out.println("10. Exit");
         System.out.print("Enter your choice: ");
         while (!scanner.hasNextInt()) {
             System.out.print("Invalid input. Enter a number: ");
             scanner.next();
         }
         choice = scanner.nextInt();

         switch (choice) {
             case 1:
                 System.out.print("Enter radius: ");
                 Circle circle = new Circle(scanner.nextDouble());
                 System.out.println("Area: " + circle.calculateArea());
                 break;
             case 2:
                 System.out.print("Enter base and height: ");
                 Triangle triangle = new Triangle(scanner.nextDouble(), scanner.nextDouble());
                 System.out.println("Area: " + triangle.calculateArea());
                 break;
             case 3:
                 System.out.print("Enter side length: ");
                 Square square = new Square(scanner.nextDouble());
                 System.out.println("Area: " + square.calculateArea());
                 break;
             case 4:
                 System.out.print("Enter length and width: ");
                 Rectangle rectangle = new Rectangle(scanner.nextDouble(), scanner.nextDouble());
                 System.out.println("Area: " + rectangle.calculateArea());
                 break;
             case 5:
                 System.out.print("Enter radius: ");
                 Sphere sphere = new Sphere(scanner.nextDouble());
                 System.out.println("Volume: " + sphere.calculateVolume());
                 break;
             case 6:
                 System.out.print("Enter side length: ");
                 Cube cube = new Cube(scanner.nextDouble());
                 System.out.println("Volume: " + cube.calculateVolume());
                 break;
             case 7:
                 System.out.print("Enter radius and height: ");
                 Cone cone = new Cone(scanner.nextDouble(), scanner.nextDouble());
                 System.out.println("Volume: " + cone.calculateVolume());
                 break;
             case 8:
                 System.out.print("Enter radius and height: ");
                 Cylinder cylinder = new Cylinder(scanner.nextDouble(), scanner.nextDouble());
                 System.out.println("Volume: " + cylinder.calculateVolume());
                 break;
             case 9:
                 System.out.print("Enter major and minor radius: ");
                 Torus torus = new Torus(scanner.nextDouble(), scanner.nextDouble());
                 System.out.println("Volume: " + torus.calculateVolume());
                 break;
             case 10:
                 System.out.println("Thank you! Exiting program. The current date and time is: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm")));
                 break;
             default:
                 System.out.println("Invalid choice.");
         }
     } while (choice != 10);

     scanner.close();
 	}
}
