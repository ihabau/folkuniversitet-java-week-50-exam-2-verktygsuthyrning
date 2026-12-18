import java.util.ArrayList;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private static final String STAFF_PASSWORD = "tool-rental";

    private final Scanner input;
    private final ArrayList<Tool> tools = new ArrayList<>();
    private int nextId = 1;
    private boolean staff;

    public Main(Scanner input) {
        this.input = input;
        tools.add(new Drill(nextId++, "Hammer drill", "Bosch", 120, true, 750));
        tools.add(new Drill(nextId++, "Compact drill", "Makita", 90, false, 450));
        tools.add(new Ladder(nextId++, "Step ladder", "Wibe", 70, true, 180));
        tools.add(new Ladder(nextId++, "Extension ladder", "Wibe", 110, false, 420));
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            new Main(input).run();
        } catch (NoSuchElementException exception) {
            System.out.println("\nInput closed. Goodbye!");
        }
    }

    private void run() {
        while (true) {
            printMenu();
            try {
                switch (readLine("Choice: ")) {
                    case "0" -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    case "1" -> showTools();
                    case "2" -> searchTools(true);
                    case "3" -> searchTools(false);
                    case "4" -> changeRole();
                    case "5" -> {
                        requireStaff();
                        addTool();
                    }
                    case "6" -> {
                        requireStaff();
                        editTool();
                    }
                    case "7" -> {
                        requireStaff();
                        Tool tool = readToolById();
                        tools.remove(tool);
                        System.out.println("Removed tool #" + tool.getId() + ".");
                    }
                    case "8" -> {
                        requireStaff();
                        Tool tool = readToolById();
                        tool.rentOut();
                        System.out.println("Rented out tool #" + tool.getId() + ": " + tool.getName() + ".");
                    }
                    case "9" -> {
                        requireStaff();
                        Tool tool = readToolById();
                        tool.returnTool();
                        System.out.println("Returned tool #" + tool.getId() + ": " + tool.getName() + ".");
                    }
                    default -> System.out.println("Invalid menu choice.");
                }
            } catch (IllegalArgumentException exception) {
                System.out.println(exception.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println("\nTool Rental");
        System.out.println("-----------------------------");
        System.out.println("1. Show all tools");
        System.out.println("2. Search by brand");
        System.out.println("3. Search by name or brand");
        if (staff) {
            System.out.println("4. Sign out");
            System.out.println("5. Add a tool");
            System.out.println("6. Edit a tool");
            System.out.println("7. Remove a tool");
            System.out.println("8. Rent out a tool");
            System.out.println("9. Return a tool");
        } else {
            System.out.println("4. Staff sign-in");
        }
        System.out.println("0. Exit");
    }

    private void showTools() {
        if (tools.isEmpty()) {
            System.out.println("There are no tools in the register.");
        }
        for (Tool tool : tools) {
            tool.show();
        }
    }

    private void searchTools(boolean brandOnly) {
        String query = readLine(brandOnly ? "Brand: " : "Name or brand: ");
        String lowerQuery = query.toLowerCase(Locale.ROOT);
        int matches = 0;
        for (Tool tool : tools) {
            boolean found;
            if (brandOnly) {
                found = !lowerQuery.isEmpty() && tool.getBrand().toLowerCase(Locale.ROOT).contains(lowerQuery);
            } else {
                found = ToolSearch.matches(tool.getName(), tool.getBrand(), query);
            }
            if (found) {
                tool.show();
                matches++;
            }
        }
        if (matches == 0) {
            System.out.println("No matching tools.");
        }
    }

    private void changeRole() {
        if (staff) {
            staff = false;
            System.out.println("Signed out.");
        } else if (STAFF_PASSWORD.equals(readLine("Staff password: "))) {
            staff = true;
            System.out.println("Signed in as staff.");
        } else {
            System.out.println("Incorrect password.");
        }
    }

    private void requireStaff() {
        if (!staff) {
            throw new IllegalArgumentException("Sign in as staff first.");
        }
    }

    private void addTool() {
        String type = readLine("Tool type (1 = drill, 2 = ladder): ");
        if (!type.equals("1") && !type.equals("2")) {
            throw new IllegalArgumentException("Choose tool type 1 or 2.");
        }
        String name = readLine("Name: ");
        String brand = readLine("Brand: ");
        int rate = readNumber(readLine("Daily rate (SEK): "));
        Tool tool;
        if (type.equals("1")) {
            int power = readNumber(readLine("Power (W): "));
            tool = new Drill(nextId, name, brand, rate, true, power);
        } else {
            int height = readNumber(readLine("Height (cm): "));
            tool = new Ladder(nextId, name, brand, rate, true, height);
        }
        tools.add(tool);
        nextId++;
        System.out.println("Added tool #" + tool.getId() + ".");
    }

    private void editTool() {
        Tool tool = readToolById();
        tool.show();
        System.out.println("Press Enter to keep the current value.");
        String name = readLine("Name: ");
        String brand = readLine("Brand: ");
        String rate = readLine("Daily rate (SEK): ");

        tool.updateDetails(
                name.isEmpty() ? tool.getName() : name,
                brand.isEmpty() ? tool.getBrand() : brand,
                rate.isEmpty() ? tool.getDailyRate() : readNumber(rate));
        System.out.println("Updated tool #" + tool.getId() + ".");
    }

    private Tool readToolById() {
        int id = readNumber(readLine("Tool ID: "));
        for (Tool tool : tools) {
            if (tool.getId() == id) {
                return tool;
            }
        }
        throw new IllegalArgumentException("No tool with ID " + id + ".");
    }

    private int readNumber(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Enter a whole number.");
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return input.nextLine().strip();
    }
}
