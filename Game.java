


import java.util.Scanner;

public class Game {
    private final Scanner sc;

    // Prefer using external Scanner to avoid conflicts: new Game(new Scanner(System.in))
    public Game(Scanner sc) {
        this.sc = sc;
    }

    // Convenience constructor if you want Game to create its own Scanner:
    // public Game() { this.sc = new Scanner(System.in); }

    // Main entry: runs the whole flow until user chooses 'n'
    public void selectShape() {
        boolean keepRunning = true;

        while (keepRunning) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. 2D Shapes");
            System.out.println("2. 3D Shapes");
            System.out.println("3. Exit");
            int mainChoice = readInt("Choose option (1-3): ");

            switch (mainChoice) {
                case 1:
                    handle2DMenu();
                    break;
                case 2:
                    handle3DMenu();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2 or 3.");
            }

            // After a full operation (user saw a result), ask whether to continue
            keepRunning = askContinue();
        }

        System.out.println("====== Game Ends ========");
    }

    // 2D menu
    private void handle2DMenu() {
        while (true) {
            System.out.println("\n--- 2D SHAPES ---");
            System.out.println("1. Rectangle");
            System.out.println("2. Square");
            System.out.println("3. Circle");
            System.out.println("4. Triangle");
            System.out.println("5. Parallelogram");
            System.out.println("6. Rhombus");
            System.out.println("7. Trapezium");
            System.out.println("8. Back to Main Menu");
            int choice = readInt("Choose 2D shape (1-8): ");

            Shape s = null;
            switch (choice) {
                case 1: s = createRectangle(); break;
                case 2: s = createSquare(); break;
                case 3: s = createCircle(); break;
                case 4: s = createTriangle(); break;
                case 5: s = createParallelogram(); break;
                case 6: s = createRhombus(); break;
                case 7: s = createTrapezium(); break;
                case 8: return; // back to main menu
                default: System.out.println("Invalid choice. Please choose 1-8."); continue;
            }

            if (s != null) {
                System.out.println("\n--- Result ---");
                s.printDetails();
                System.out.println("--------------\n");
                return; // after showing one result, go back to main menu and ask continue
            }
        }
    }

    // 3D menu
    private void handle3DMenu() {
        while (true) {
            System.out.println("\n--- 3D SHAPES ---");
            System.out.println("1. Cube");
            System.out.println("2. Cuboid");
            System.out.println("3. Cone");
            System.out.println("4. Sphere");
            System.out.println("5. Cylinder");
            System.out.println("6. Tetrahedron");
            System.out.println("7. Back to Main Menu");
            int choice = readInt("Choose 3D shape (1-7): ");

            Shape s = null;
            switch (choice) {
                case 1: s = createCube(); break;
                case 2: s = createCuboid(); break;
                case 3: s = createCone(); break;
                case 4: s = createSphere(); break;
                case 5: s = createCylinder(); break;
                case 6: s = createTetrahedron(); break;
                case 7: return; // back to main menu
                default: System.out.println("Invalid choice. Please choose 1-7."); continue;
            }

            if (s != null) {
                System.out.println("\n--- Result ---");
                s.printDetails();
                System.out.println("--------------\n");
                return; // after showing one result, go back to main menu and ask continue
            }
        }
    }

    // Ask user if they want to continue (y/n)
    private boolean askContinue() {
        while (true) {
            System.out.print("Do you want to continue? (y/n): ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("Please type 'y' or 'n'.");
                continue;
            }
            char ch = Character.toLowerCase(line.charAt(0));
            if (ch == 'y') return true;
            if (ch == 'n') return false;
            System.out.println("Invalid input. Please press 'y' to continue or 'n' to exit.");
        }
    }

    // ---------- Input helpers ----------
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number (e.g. 3.5).");
            }
        }
    }

    // ---------- 2D creators ----------
    private Shape createRectangle() {
        double length = readDouble("Enter length: ");
        double width  = readDouble("Enter width : ");
        return new rectangle(length, width);
    }

    private Shape createSquare() {
        double side = readDouble("Enter side: ");
        return new Square(side);
    }

    private Shape createCircle() {
        double r = readDouble("Enter radius: ");
        return new Circle(r);
    }

    private Shape createTriangle() {
        System.out.println("Enter three sides of triangle:");
        double a = readDouble(" Side a: ");
        double b = readDouble(" Side b: ");
        double c = readDouble(" Side c: ");
        return new triangle(a, b, c);
    }

    private Shape createParallelogram() {
        double base = readDouble("Enter base: ");
        double height = readDouble("Enter height: ");
        double side = readDouble("Enter adjacent side length: ");
        return new Parallelogram(base, height, side);
    }

    private Shape createRhombus() {
        double d1 = readDouble("Enter diagonal 1: ");
        double d2 = readDouble("Enter diagonal 2: ");
        double side = readDouble("Enter side length: ");
        return new Rhombus(d1, d2, side);
    }

    private Shape createTrapezium() {
        System.out.println("Enter four sides (a and b are parallel) and height:");
        double a = readDouble(" Side a (parallel): ");
        double b = readDouble(" Side b (parallel): ");
        double c = readDouble(" Side c: ");
        double d = readDouble(" Side d: ");
        double height = readDouble(" Height: ");
        return new Trapezium(a, b, c, d, height);
    }

    // ---------- 3D creators ----------
    private Shape createCube() {
        double side = readDouble("Enter side: ");
        return new cube(side);
    }

    private Shape createCuboid() {
        double l = readDouble("Enter length: ");
        double w = readDouble("Enter width : ");
        double h = readDouble("Enter height: ");
        return new Cuboid(l, w, h);
    }

    private Shape createCone() {
        double r = readDouble("Enter radius: ");
        double h = readDouble("Enter height: ");
        return new Cone(r, h);
    }

    private Shape createSphere() {
        double r = readDouble("Enter radius: ");
        return new Sphere(r);
    }

    private Shape createCylinder() {
        double r = readDouble("Enter radius: ");
        double h = readDouble("Enter height: ");
        return new Cylinder(r, h);
    }

    private Shape createTetrahedron() {
        double side = readDouble("Enter side length: ");
        return new Tetrahedron(side);
    }
}

