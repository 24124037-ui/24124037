import java.io.*;
import java.util.Scanner;

public class BookShop {

    static final String FILE_NAME = "books.txt";

    public static void addBook() {
        try {
            Scanner sc = new Scanner(System.in);
            FileWriter fw = new FileWriter(FILE_NAME, true);
            BufferedWriter bw = new BufferedWriter(fw);

            System.out.print("Enter Book ID: ");
            String id = sc.nextLine();

            System.out.print("Enter Book Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Author Name: ");
            String author = sc.nextLine();

            System.out.print("Enter Price: ");
            String price = sc.nextLine();

            bw.write(id + "," + name + "," + author + "," + price);
            bw.newLine();
            bw.close();

            System.out.println("Book Added Successfully!");
        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }

    public static void viewBooks() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("ID: " + data[0] +
                        ", Name: " + data[1] +
                        ", Author: " + data[2] +
                        ", Price: " + data[3]);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    public static void searchBook() {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter Book ID to search: ");
            String searchId = sc.nextLine();

            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equals(searchId)) {
                    System.out.println("Book Found:");
                    System.out.println("ID: " + data[0] +
                            ", Name: " + data[1] +
                            ", Author: " + data[2] +
                            ", Price: " + data[3]);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Book not found.");
            }

            br.close();
        } catch (IOException e) {
            System.out.println("Error searching file.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    viewBooks();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    System.out.println("Thank You");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        } while (choice != 4);
    }
}
