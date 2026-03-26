import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        JuiceDAO dao    = new JuiceDAO();
        Scanner scanner = new Scanner(System.in);
        int choice      = 0;

        while (choice != 6) {
            System.out.println("\n==============================");
            System.out.println("  🍹 Juice Bar Management    ");
            System.out.println("        System               ");
            System.out.println("==============================");
            System.out.println("1. Add Juice");
            System.out.println("2. View All Juices");
            System.out.println("3. Search by Category");
            System.out.println("4. Update Juice");
            System.out.println("5. Delete Juice");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter juice name                        : ");
                    String jName = scanner.nextLine();
                    System.out.print("Enter ingredients                       : ");
                    String ingredients = scanner.nextLine();
                    System.out.print("Enter size (Small/Medium/Large)         : ");
                    String size = scanner.nextLine();
                    System.out.print("Enter price (e.g. 150.00)               : ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Enter category (Fruit/Veggie/Mixed)     : ");
                    String category = scanner.nextLine();
                    System.out.print("Enter availability (Available/Sold Out) : ");
                    String availability = scanner.nextLine();
                    dao.addJuice(jName, ingredients, size, price, category, availability);
                    break;

                case 2:
                    dao.viewAllJuices();
                    break;

                case 3:
                    System.out.print("Enter category to search (Fruit/Veggie/Mixed): ");
                    String searchCat = scanner.nextLine();
                    dao.searchByCategory(searchCat);
                    break;

                case 4:
                    System.out.print("Enter Juice ID to update  : ");
                    int uid = scanner.nextInt();
                    System.out.print("Enter new price           : ");
                    double newPrice = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Enter new availability    : ");
                    String newAvail = scanner.nextLine();
                    dao.updateJuice(uid, newPrice, newAvail);
                    break;

                case 5:
                    System.out.print("Enter Juice ID to delete: ");
                    int did = scanner.nextInt();
                    dao.deleteJuice(did);
                    break;

                case 6:
                    System.out.println("Goodbye! 👋 Come back for fresh juices!");
                    break;

                default:
                    System.out.println("⚠️ Invalid choice. Try again.");
            }
        }
        scanner.close();
    }
}