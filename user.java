

import java.util.Scanner;

public class user {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Game g = new Game(sc);
        String line;

        do {
            g.selectShape();
            System.out.print("Enter 'y' to continue or any other key to exit: ");
            line = sc.nextLine().trim();
            // If Game used nextLine() internally, nextLine() here will be consistent.
        } while (!line.isEmpty() && (line.charAt(0) == 'Y' || line.charAt(0) == 'y'));

        System.out.println("====== Game Ends ========");
        sc.close();
    }
}
