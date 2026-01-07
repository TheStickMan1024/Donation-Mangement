package boundary;

import entity.*;
import utility.MessageUI;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;
import adt.ListInterface;

/**
 *
 * @author Kat Tan
 */
public class DistributionMaintenanceUI {

    private Scanner scanner = new Scanner(System.in);

    public int getMenuChoice() {
        System.out.println("\nMAIN MENU");
        System.out.println("1. Create new distribution");
        System.out.println("2. List all distributions");
        System.out.println("3. Update distribution status");
        System.out.println("4. Delete distribution");
        System.out.println("5. Summary Reports");
        System.out.println("0. Quit");
        System.out.print("Enter choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        System.out.println();
        return choice;
    }

    public void listAllDistributions(String outputStr) {
        System.out.println("\nList of Distributions:\n" + outputStr);
    }

    public void DoneeTitile() {
        System.out.println("-------------------------------------------------------------------------------------------------------------------------");
        System.out.println("|No.| |ID|       |Name|                         |Category|      |Email|                       |Phone Number|");
        System.out.println("--------------------------------------------------------------------------------------------------------------------------");
    }

    public void printDistributionDetails(ListInterface<Distribution> distribute) {
        System.out.println("Donation Distribution Details");
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("|No.| |ID|       |Name|                         |Category|      |Status|             |Cash Distributed (RM)|         |Items Distributed|                |");
        System.out.println("|-------------------------------------------------------------------------------------------------------------------------------------------------------|");

        for (int i = 1; i <= distribute.getNumberOfEntries(); i++) {
            Distribution distribution = distribute.getEntry(i);
            Donee donee = distribution.getDonee();

            System.out.printf("|%-5d %-10s %-30s %-15s %-20s %-15.2f \n",
                    i,
                    distribution.getDistributionID(),
                    donee.getName(),
                    donee.getCategory(),
                    distribution.getDistributionStatus(),
                    distribution.getAssignedItems().getEntry(1).getCash());

            for (int j = 1; j <= distribution.getAssignedItems().getNumberOfEntries(); j++) {
                Donation donation = distribution.getAssignedItems().getEntry(j);
                for (int k = 1; k <= donation.getDonateItem().getNumberOfEntries(); k++) {
                    DonationItem item = donation.getDonateItem().getEntry(k);
                    System.out.printf("|                                                                                                                    | %-17s - %-4d |\n",
                            item.getItemName(), item.getQuantity());
                }
            }
            System.out.println("|---------------------------------------------------------------------------------------------------------------------------------------------------------");
        }
    }

    public void summaryReport1(Donation SumUp) {
        Donation sum = SumUp;
        DonationItem leastDistributedItem = null;
        int leastQuantity = Integer.MAX_VALUE;

        DonationItem mostDistributedItem = null;
        int mostQuantity = Integer.MIN_VALUE;

        System.out.println("\nSummary Report");
        System.out.println("==============");
        // Display the total cash distributed
        System.out.printf("Total Cash Distributed: $%.2f%n", sum.getCash());

        System.out.print("------------------");

        System.out.println("\nItems Distributed:");
        System.out.println("------------------");
        System.out.printf("%-20s %10s%n", "Item Name", "Quantity");
        System.out.printf("%-20s %10s%n", "---------", "--------");

        // Display the list of items distributed using a proper for loop
        System.out.println("Items Distributed:");
        for (int i = 1; i < sum.getDonateItem().getNumberOfEntries(); i++) {
            DonationItem item = sum.getDonateItem().getEntry(i);
            int quantity = item.getQuantity();

            if (quantity < leastQuantity) {
                leastQuantity = quantity;
                leastDistributedItem = item;
            }

            if (quantity > mostQuantity) {
                mostQuantity = quantity;
                mostDistributedItem = item;
            }

            System.out.printf("%-20s %10d%n", item.getItemName(), item.getQuantity());
        }

        if (leastDistributedItem != null) {
            System.out.printf("%nLeast Distributed Item:%n");
            System.out.printf("%-20s %10s%n", "---------", "--------");
            System.out.printf("%-20s %10d%n", leastDistributedItem.getItemName(), leastQuantity);
        }

        if (mostDistributedItem != null) {
            System.out.printf("%nMost Distributed Item:%n");
            System.out.printf("%-20s %10s%n", "---------", "--------");
            System.out.printf("%-20s %10d%n", mostDistributedItem.getItemName(), mostQuantity);
        }
    }

    public int selectItem(String category) {
        int choice = -1;

        // Display items based on the category
        System.out.println("Please select an item from the " + category + " category:");
        switch (category) {
            case "Food":
                System.out.println("1. Bread");
                System.out.println("2. Biscuits");
                System.out.println("3. Rice");
                System.out.println("4. Noodle");
                break;
            case "Furniture":
                System.out.println("1. Table");
                System.out.println("2. Chair");
                System.out.println("3. Bed");
                System.out.println("4. Cabinet");
                break;
            default:
                System.err.println("Unknown category: " + category);
                return choice; // Early exit if category is unknown
        }

        // Option to go back to category selection
        System.out.println("0. Back to category selection");

        // Prompt the user to make a selection
        System.out.print("Enter your choice (0 to go back): ");
        try {
            choice = scanner.nextInt();

            // Validate choice based on the displayed options
            if (choice < 0 || choice > 4) {
                System.err.println("Invalid choice. Please select a number from the list.");
                choice = -1; // Reset choice to an invalid state to prompt again
            }

        } catch (InputMismatchException e) {
            System.err.println("Invalid input. Please enter a valid number.");
            scanner.nextLine(); // Clear the buffer
            choice = -1; // Reset choice to an invalid state to prompt again
        }

        return choice;
    }

    public String inputDistributionID() {
        System.out.print("Enter distribution ID: ");
        return scanner.nextLine();
    }

    public Date inputDate(String prompt) {
        System.out.print(prompt);
        String dateString = scanner.nextLine();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            return sdf.parse(dateString);
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            return null;
        }
    }

    public String inputDistributionStatus() {
        System.out.print("Enter distribution status: ");
        return scanner.nextLine();
    }

    public Donee inputDonee() {
        System.out.print("Enter the donee ID: ");
        String id = scanner.nextLine();
        return new Donee(id, "", "", "", "", null);
    }

    public int ItemChoice() {
        System.out.println("1. Item");
        System.out.println("2. Cash");
        System.out.print("Do you want to add cash or item: ");
        int choice = scanner.nextInt();
        return choice;
    }

    public int itemCategorySelection() {
        System.out.println("------------------------------");
        System.out.println("     Select Item Category ");
        System.out.println("------------------------------");
        System.out.println("1. Food");
        System.out.println("2. Furniture");
        System.out.println("3. Cash");
        System.out.println("0. Back");
        System.out.print("Input 0 - 3: ");
        int choice = scanner.nextInt();
        return choice;
    }

    public int food() {
        System.out.println("------------------------------");
        System.out.println("          Select Food");
        System.out.println("------------------------------");
        System.out.println("1. Bread");
        System.out.println("2. Boscuit");
        System.out.println("3. Rice");
        System.out.println("4. Noodle");
        System.out.println("0. Back");
        System.out.print("Input 0 - 4: ");
        int choice = scanner.nextInt();
        return choice;
    }

    public int furniture() {
        System.out.println("------------------------------");
        System.out.println("       Select Furniture");
        System.out.println("------------------------------");
        System.out.println("1. Table");
        System.out.println("2. Chair");
        System.out.println("3. Bed");
        System.out.println("4. Cabinet");
        System.out.println("0. Back to Donation Distribution Management Menu");
        System.out.print("Input 0 - 4: ");
        int choice = scanner.nextInt();
        return choice;
    }

    public String inputDoneeID() {
        System.out.print("Input Donee ID: ");
        String id = scanner.nextLine();
        return id;
    }

    public String inputItemID() {
        System.out.print("Enter item ID: ");
        String itemID = scanner.nextLine();
        return itemID;
    }

    public int inputItemQuantity() {
        System.out.print("Enter item quantity: ");
        int quantity = Integer.parseInt(scanner.nextLine());
        return quantity;
    }

    public double inputCashAmount() {
        System.out.print("Enter cash amount: ");
        double amount = Double.parseDouble(scanner.nextLine());
        return amount;
    }

    public DonationItem inputDonationItemDetails() {
        System.out.print("Enter donation item id: ");
        String id = scanner.nextLine();
        System.out.print("Enter donation item description: ");
        String description = scanner.nextLine();
        System.out.print("Enter donation item donationDate: ");
        String dateString = scanner.nextLine();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        System.out.print("Enter donation item name: ");
        String itemName = scanner.nextLine();
        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();
        return new DonationItem(id, description, itemName, quantity);
    }

    public Character distributionComfirmation() {
        System.out.print("Do you want to continue distributing items (Y) or finalize (N)?: ");
        Character choice = scanner.next().charAt(0);
        return choice;
    }

    public String partialDistributionConfirmation() {
        System.out.print("Are you sure you want to distribute items/cash partially? (Y/N): ");
        String choice = scanner.nextLine();
        return choice;
    }

    public String DistributionIDToUpdate() {
        System.out.print("Enter the Distribution ID to update: ");
        String distributionID = scanner.nextLine();
        return distributionID;
    }

    public String DistributionIDToDelete() {
        System.out.print("Enter the Distribution ID to delete: ");
        String distributionID = scanner.nextLine();
        return distributionID;
    }

    public String distributionStatusUpdate() {
        System.out.print("Enter new status (or press Enter to keep current): ");
        String newStatus = scanner.nextLine();
        return newStatus;
    }

    public String distributionDoneeUpdate() {
        System.out.print("Update Donee? (Y/N): ");
        String updateDonee = scanner.nextLine();
        return updateDonee;
    }

    public String distributionDateUpdate() {
        System.out.print("Update Distribution Date? (Y/N): ");
        String updateDate = scanner.nextLine();
        return updateDate;
    }

    public String distributionAssignedItemUpdate() {
        System.out.print("Update Assigned Items? (Y/N): ");
        String updateItems = scanner.nextLine();
        return updateItems;
    }

    public int ItemModifyOption() {
        System.out.println("Options: ");
        System.out.println("1. Add Item");
        System.out.println("2. Remove Item");
        System.out.println("3. Modify Item");
        System.out.println("4. Done");

        System.out.print("Choose an option: ");
        int option = Integer.parseInt(scanner.nextLine());

        return option;
    }

    public int selectUpdateOption() {
        System.out.println("Select what you want to update:");
        System.out.println("1. Update Items");
        System.out.println("2. Update Donee");
        System.out.println("3. Update Status");
        System.out.println("0. Exit");

        System.out.print("Enter the Choice: ");
        int choice = scanner.nextInt();
        return choice;
    }

    public int selectItemCategory() {
        System.out.println("Select item category:");
        System.out.println("1. Food");
        System.out.println("2. Furniture");
        System.out.println("0. Cancel");

        int categoryChoice = scanner.nextInt();
        return categoryChoice;
    }

    public Character updateConfirmation() {
        System.out.print("Do you want to continue update this distribution(Y) or finalize (N)? ");
        Character choice = scanner.next().charAt(0);
        return choice;
    }

    public Character removeComfirmation() {
        System.out.print("Are you sure you want to remove this distribution? (Y/N): ");
        char comfirm = scanner.next().charAt(0);
        return comfirm;
    }

    public int selectStatus() {
        System.out.print("Select new status:");

        int statusChoice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return statusChoice;
    }
}
