import java.util.ArrayList;
import java.util.Scanner;

public class main {
    private static ArrayList<String> list = new ArrayList<>();
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        String menuChoice = "";
        boolean done = false;

        do {
            displayList();
            displayMenu();
            menuChoice = SafeInput.getRegExString(in, "Enter your choice [A, D, I, P, Q]", "[AaDdIiPpQq]");
            menuChoice = menuChoice.toUpperCase();

            switch (menuChoice) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "I":
                    insertItem();
                    break;
                case "P":
                    displayList();
                    break;
                case "Q":
                    done = quitProgram();
                    break;
            }
        } while (!done);

        System.out.println("Goodbye!");
    }

    private static void displayMenu() {
        System.out.println("\nMenu Options:");
        System.out.println("A - Add an item to the list");
        System.out.println("D - Delete an item from the list");
        System.out.println("I - Insert an item into the list");
        System.out.println("P - Print the list");
        System.out.println("Q - Quit the program");
    }

    private static void displayList() {
        System.out.println("\n-----------------------------------------");
        if (list.isEmpty()) {
            System.out.println("The list is currently empty.");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%d. %s\n", i + 1, list.get(i));
            }
        }
        System.out.println("-----------------------------------------");
    }

    private static void addItem() {
        String item = SafeInput.getNonZeroLenString(in, "Enter the item to add");
        list.add(item);
    }

    private static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("Nothing");
            return;
        }
        displayList();
        int itemNum = SafeInput.getRangedInt(in, "Enter the item number to delete", 1, list.size());
        list.remove(itemNum - 1);
    }

    private static void insertItem() {
        if (list.isEmpty()) {
            System.out.println("empty");
            addItem();
            return;
        }
        displayList();
        int position = SafeInput.getRangedInt(in, "Enter the position number to insert at", 1, list.size() + 1);
        String item = SafeInput.getNonZeroLenString(in, "Enter the item to insert");
        list.add(position - 1, item);
    }

    private static boolean quitProgram() {
        return SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
    }
}