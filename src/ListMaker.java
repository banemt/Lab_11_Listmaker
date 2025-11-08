import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        int item = 0;
        boolean done = false;

        while (!done) {
            displayMenu();
            displayList(list);
            System.out.println();
            String choice = SafeInput.getRegExString(in, "Enter a command [AaDdIiPpQq]: ", "[AaDdIiPpQq]");

            if (choice.equalsIgnoreCase("A")) {
                addItem(list, in);
            } else if (choice.equalsIgnoreCase("D")) {
                deleteItem(list, in);
            } else if (choice.equalsIgnoreCase("I")) {
                insertItem(list, in);
            } else if (choice.equalsIgnoreCase("P")) {
                displayList(list);
            } else if (choice.equalsIgnoreCase("Q")) {
                done = quit(in);
            } else {
                System.out.println("Invalid choice, input another option: ");
                displayMenu();
            }
        }
    }

    private static void displayMenu() {
        System.out.println("List Maker Menu: ");
        System.out.println("A - Add an item || D - Delete an item || I - Insert item || P - Print the List || Q - Quit");
    }

    private static void displayList(ArrayList<String> list) {
        System.out.println("\nList: ");
            for (int i = 0; i < list.size(); i++) {
                System.out.printf("%d: %s%n", i ,list.get(i));
            }
        }

    private static void addItem(ArrayList<String> list, Scanner in){
        String item = SafeInput.getNonZeroLenString(in, "Enter an item: ");
        list.add(item);
        System.out.println("New Item: " + item + " has been added");
    }

    private static void deleteItem(ArrayList<String> list, Scanner in) {
        int index = SafeInput.getRangeInt(in,"Enter item number to delete: ", 0, list.size()-1);
        list.remove(index);
    }

    private static void insertItem(ArrayList<String> list, Scanner in) {
        String item = SafeInput.getNonZeroLenString(in, "Insert an item: ");
        int index = SafeInput.getRangeInt(in, "Enter location to insert item: ", 0, list.size());
        list.add(index, item);
        System.out.println("New Item: " + item + " has been inserted!");
    }

    private static boolean quit(Scanner in) {
        return SafeInput.getYNConfirm(in,"Are you sure you want to quit?");
    }
}