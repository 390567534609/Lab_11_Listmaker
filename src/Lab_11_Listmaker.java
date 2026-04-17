import java.util.ArrayList;
import java.util.Scanner;
    public class Lab_11_Listmaker {

        private static ArrayList<String> myArrList = new ArrayList<>();
        private static Scanner pipe = new Scanner(System.in);

        public static void main(String[] args) {
            boolean quit = false;
            String command = "";

            do {
                displayList();
                command = SafeInput.getRegExString(pipe, "Menu: A-Add D-Delete I-Insert P-Print Q-Quit", "[AaDdIiPpQq]");

                switch (command.toUpperCase()) {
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
                        break;
                    case "Q":
                        if (SafeInput.getYNConfirm(pipe, "Are you sure you want to leave?")) {
                            quit = true;
                        }
                        break;
                }
            } while (!quit);

            System.out.println("Program terminated.");
        }

        private static void displayList() {
            System.out.println("\n--------------------------------------");
            if (myArrList.isEmpty()) {
                System.out.println("\tThe list is empty.");
            } else {
                for (int i = 0; i < myArrList.size(); i++) {
                    System.out.printf("\t%d. %s\n", i + 1, myArrList.get(i));
                }
            }
            System.out.println("--------------------------------------");
        }

        private static void addItem() {
            String item = SafeInput.getNonZeroLenString(pipe, "Enter the item to add to the end");
            myArrList.add(item);
        }

        private static void deleteItem() {
            if (myArrList.isEmpty()) {
                System.out.println("Error there is Nothing to delete.");
                return;
            }
            int low = 1;
            int high = myArrList.size();
            int target = SafeInput.getRangedInt(pipe, "Enter the item number to delete", low, high);

            myArrList.remove(target - 1);
        }

        private static void insertItem() {
            if (myArrList.isEmpty()) {
                addItem();
                return;
            }
            int low = 1;
            int high = myArrList.size() + 1;
            int position = SafeInput.getRangedInt(pipe, "Enter the position to insert at", low, high);
            String item = SafeInput.getNonZeroLenString(pipe, "Enter the thing to insert");

            myArrList.add(position - 1, item);
        }

    }
