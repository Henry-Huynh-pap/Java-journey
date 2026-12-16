import java.util.ArrayList;
import java.util.Scanner;

class Building {
    protected String id;
    protected int quantity;
    protected double price;

    public Building(String id, int quantity, double price) {
        this.id = id;
        this.quantity = quantity;
        this.price = price;
    }

    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public String getId(){
        return id;
    }

    public void display() {
        System.out.print("Id: " + id + ", Quantity: " + quantity + ", Price: " + price);
    }
}

class Cement extends Building {
    private String type;

    public Cement(String id, int quantity, double price, String type) {
        super(id, quantity, price);
        this.type = type;
    }

    @Override
    public void display() {
        super.display();
        System.out.println(", Type: " + type + " (Cement)");
    }
}

class Wood extends Building {
    private String color;

    public Wood(String id, int quantity, double price, String color) {
        super(id, quantity, price);
        this.color = color;
    }

    @Override
    public void display() {
        super.display();
        System.out.println(", Color: " + color + " (Wood)");
    }
}

class BuildingManagement {
    private ArrayList<Building> list = new ArrayList<>();

    public void add(Building b) {
        list.add(b);
        System.out.println("Added successfully!");
    }

    public void searchById(String id) {
        boolean found = false;
        for (Building b : list) {
            if (b.getId().equals(id)) {
                b.display();
                found = true;
            }
        }
        if (!found) System.out.println("Not found.");
    }

    public void displayHighQuantity() {
        if (list.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }
        int max = list.get(0).getQuantity();
        for (Building b : list) {
            if (b.getQuantity() > max) max = b.getQuantity();
        }
        for (Building b : list) {
            if (b.getQuantity() == max) b.display();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BuildingManagement manager = new BuildingManagement();
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add new building material");
            System.out.println("2. Search by Id");
            System.out.println("3. Display material with highest quantity");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Type (1 = Cement, 2 = Wood): ");
                    int type = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Id: ");
                    String id = sc.nextLine();
                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    sc.nextLine();

                    if (type == 1) {
                        System.out.print("Cement type: ");
                        String t = sc.nextLine();
                        manager.add(new Cement(id, quantity, price, t));
                    } else {
                        System.out.print("Wood color: ");
                        String c = sc.nextLine();
                        manager.add(new Wood(id, quantity, price, c));
                    }
                    break;
                case 2:
                    System.out.print("Enter Id: ");
                    String p = sc.nextLine();
                    manager.searchById(p);
                    break;
                case 3:
                    manager.displayHighQuantity();
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}