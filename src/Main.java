import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        ProductDAO productDAO = new ProductDAO();
        OrderDAO orderDAO = new OrderDAO();  // ✅ changed here

        int choice;

        do {
            System.out.println("\n===== E-COMMERCE MENU =====");
            System.out.println("1. Register User");
            System.out.println("2. Login User");
            System.out.println("3. Add Product");
            System.out.println("4. View Products");
            System.out.println("5. Add to Cart");
            System.out.println("6. View Cart");
            System.out.println("7. Place Order");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    userDAO.register("John", "john@gmail.com", "1234");
                    break;

                case 2:
                    boolean login = userDAO.login("john@gmail.com", "1234");
                    System.out.println(login ? "Login Successful" : "Login Failed");
                    break;

                case 3:
                    productDAO.addProduct("Laptop", 50000, 10);
                    break;

                case 4:
                    productDAO.viewProducts();
                    break;

                case 5:
                    orderDAO.addToCart(1, 1, 2); // userId, productId, qty
                    break;

                case 6:
                    orderDAO.viewCart(1);
                    break;

                case 7:
                    orderDAO.placeOrder(1); // 🔥 transaction-based order
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}