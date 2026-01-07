/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import adt.*;
import boundary.DistributionMaintenanceUI;
import dao.*;
import entity.*;
import utility.MessageUI;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class DistributionControl {

//    private ListInterface<Distribution> control.Main.distributions = new SortedArrayList<>();
//    private ListInterface<Donee> control.Main.donee = new SortedArrayList<>();
//    public ListInterface<DonationItem> control.Main.inventory = new SortedArrayList<>();
//    private ListInterface<Donee> requestList = new SortedArrayList<>();
    private DistributionMaintenanceUI ui = new DistributionMaintenanceUI();
//    private DistributionDAO control.Main.distributionDAO = new DistributionDAO();
//    private DonationItemDAO donationItemDAO = new DonationItemDAO();
    Scanner scanner = new Scanner(System.in);

    public DistributionControl() {

    }

    public void runDistributionManagement() {
        int choice = 0;
        do {
            try {
                choice = ui.getMenuChoice();
                switch (choice) {
                    case 0:
                        MessageUI.displayExitMessage();
                        break;
                    case 1:
                        createDistribution();
                        break;
                    case 2:
                        ui.printDistributionDetails(listDistribute());
                        break;
                    case 3:
                        updateDistribution();
                        break;
                    case 4:
                        ui.printDistributionDetails(listDistribute());
                        removeDistribution();
                        break;
                    case 5:
                        ui.printDistributionDetails(listDistribute());
                         ui.summaryReport1(SumUp());
                        break;
                }
            } catch (InputMismatchException e) {
                MessageUI.displayInvalidChoiceMessage();
            }

        } while (choice != 0);
    }

//    public Donee SelectDoneeById(String id) {
//        Donee searchKey = new Donee(id, "", "", "", "", null);
//        int index = control.Main.donee.binarySearch(searchKey);
//        if (index >= 0) {
//            return control.Main.donee.getEntry(index + 1);
//        }
//        return null;
//    }
    public Donee SelectDoneeById(String id) {
        String idPattern = "^DNE\\d{4}$";

        if (id == null || !id.matches(idPattern)) {
            System.out.println("Error: Invalid ID format. Please enter a valid ID in the format of DNExxxx.");
            return null;
        }

        Donee searchKey = new Donee(id, "", "", "", "", null);
        int index = control.Main.donee.binarySearch(searchKey);
        if (index >= 0) {
            return control.Main.donee.getEntry(index + 1);
        }

        return null;
    }

    public void DisplayDoneeList() {
        ui.DoneeTitile();

        for (int i = 1; i <= control.Main.donee.getNumberOfEntries(); i++) {
            System.out.println(String.format("%-5d %-10s %-30s %-15s %-30s %-10s", i, control.Main.donee.getEntry(i).getId(), control.Main.donee.getEntry(i).getName(), control.Main.donee.getEntry(i).getCategory(), control.Main.donee.getEntry(i).getEmail(), control.Main.donee.getEntry(i).getPhoneNo()));
        }
    }

    public void createDistribution() {
        double cash = 0;
        Donee theOne = null;
        ListInterface<DonationItem> assignItem = new SortedArrayList<>();
        boolean isItemDistributePossible = true;

        DisplayDoneeList();
        while (theOne == null) {
            theOne = SelectDoneeById(ui.inputDoneeID());

            if (theOne == null) {
                System.out.println("No such Donee. Please select a valid donee.");
            }
        }

        boolean continueDistribute = true;

        while (continueDistribute) {
            int categoryChoice = 0;
            try {
                categoryChoice = ui.itemCategorySelection();
            } catch (InputMismatchException ex) {
                System.err.println("Invalid input for category selection.");
                continue; // Retry the loop for a valid input
            }

            switch (categoryChoice) {
                case 0:
                    isItemDistributePossible = false;
                    continueDistribute = false;
                    break;
                case 1:
                    // Handle Food category
                    if (!handleItems("Food", assignItem, theOne)) {
                        return; // Exit if distribution is cancelled
                    }
                    break;
                case 2:
                    // Handle Furniture category
                    if (!handleItems("Furniture", assignItem, theOne)) {
                        return; // Exit if distribution is cancelled
                    }
                    break;
                case 3:
                    // Handle cash donation
                    cash += inputCash(cash);
                    break;
                default:
                    System.err.println("Invalid category choice.");
                    break;
            }

            // Prompt user to decide if they want to continue or finalize
            if (isItemDistributePossible) {
                Character decision;
                do {
                    decision = Character.toUpperCase(ui.distributionComfirmation());

                    if (decision == 'Y') {
                        continueDistribute = true; // Continue distributing items
                    } else if (decision == 'N') {
                        continueDistribute = false; // Finalize distribution
                        finalizeDistribution(assignItem, cash, theOne);
                    } else {
                        System.err.println("Invalid input. Please enter 'Y' to continue or 'N' to finalize.");
                    }
                } while (decision != 'Y' && decision != 'N'); // Repeat prompt if input is invalid
            }
        }

        // Display success message if distribution finalized
        MessageUI.distributeSuccess();
        ui.printDistributionDetails(listDistribute());
    }

    private boolean handleItems(String category, ListInterface<DonationItem> assignItem, Donee theOne) {
        int itemChoice;
        do {
            itemChoice = ui.selectItem(category); // Call the selectItem method

            if (itemChoice == 0) {
                // Go back to category selection
                return true;
            } else if (itemChoice > 0) {
                // Handle valid item selection
                DonationItem item = control.Main.itemList.getEntry(itemChoice);
                assignItem.add(insertDistribute(theOne, category, item, assignItem));
            }
        } while (itemChoice >= 0); // Continue until valid option is selected

        return true; // Continue if no exit condition met
    }

    private void finalizeDistribution(ListInterface<DonationItem> assignItem, double cash, Donee theOne) {
        if (assignItem.getNumberOfEntries() > 0 || cash > 0) {
            ListInterface<Donation> sortedDistribution = new SortedArrayList<>();
            Donation donationDistribute = new Donation(assignItem, cash);
            sortedDistribution.add(donationDistribute);

            // Create the distribution and add to the main control list
            Distribution distribution = new Distribution(generateDistributionID(), "Delivering", sortedDistribution, theOne);
            control.Main.distributions.add(distribution);
        }
    }

    public DonationItem insertDistribute(Donee doneeDetails, String itemCategory, DonationItem item, ListInterface<DonationItem> donateItem) {
        Integer qty = inputItemQty(item, doneeDetails, donateItem);
        if (qty >= 0) {
            return new DonationItem(item.getItemID(), item.getCategory(), item.getItemName(), qty);
        }
        return new DonationItem("", "", "", 0);
    }

    public double inputCash(double cashDistributed) {
        Donation donationTotal = checkTotal();
        double cashSubstract = 0;
        double cash = 0;
        do {
            try {
                donationTotal = checkTotal();
                cashSubstract = 0;
                System.out.println("[ Cash ] remaining : " + (donationTotal.getCash() - cashDistributed));
                System.out.print("Enter cash donation: ");
                cash = new Scanner(System.in).nextDouble();

                cashSubstract = donationTotal.getCash() - cash;

                if (cashSubstract < 0) {
                    System.err.println("Insufficient cash available. [ 0 - Exit ]\n");
                }

            } catch (InputMismatchException ex) {
                cash = -1;
            }
        } while (cashSubstract < 0 || cash < 0);

        return cash;
    }

    public ListInterface<DonationItem> itemInputDeduct(ListInterface<DonationItem> item) {
        ListInterface<DonationItem> distributionItemList = control.Main.donationItemInitializer.DonationItemZeroInitializer();

        for (int i = 1; i <= item.getNumberOfEntries(); i++) {

            int index = distributionItemList.contains(item.getEntry(i));
            distributionItemList.getEntry(index + 1).setQuantity(distributionItemList.getEntry(index + 1).getQuantity() + item.getEntry(i).getQuantity());
        }
        return distributionItemList;
    }

    public Donation checkTotal() {
        double cash = 0;

        for (int j = 1; j <= control.Main.DonationList.getNumberOfEntries(); j++) {
            cash += control.Main.DonationList.getEntry(j).getCash();
        }

        for (int i = 1; i <= control.Main.distributions.getNumberOfEntries(); i++) {
            cash -= control.Main.distributions.getEntry(i).getAssignedItems().getEntry(1).getCash();
        }

        ListInterface<DonationItem> qtyExist = new SortedArrayList<>();
        for (int i = 1; i <= control.Main.itemList.getNumberOfEntries(); i++) {
            qtyExist.add(control.Main.itemList.getEntry(i));
        }

        Donation donationItemQty = new Donation(qtyExist, cash);

        return donationItemQty;
    }

    public Integer inputItemQty(DonationItem item, Donee doneeDetails, ListInterface<DonationItem> donateItem) {
        boolean valid = true;
        boolean itemRemainCheck = true;
        boolean itemRequestCheck = true;
        Integer qty = 0;
        Donation donationTotal = checkTotal();
        int index = donationTotal.getDonateItem().binarySearch(item);
        DonationItem itemInfo = donationTotal.getDonateItem().getEntry(index + 1);

        int doneeIndex = control.Main.donee.contains(doneeDetails) + 1;
        ListInterface<Donee> remain = requestRemain(control.Main.donee, itemDistribute());
//        index = remain.getEntry(doneeIndex).getRequestItem().getEntry(1).getDonateItem().contains(item);
        index = remain.getEntry(doneeIndex).getRequestList().getDonateItem().contains(item);
        DonationItem remainInfo = remain.getEntry(doneeIndex).getRequestList().getDonateItem().getEntry(index + 1);

        ListInterface<DonationItem> qtyInList = itemInputDeduct(donateItem);
        index = qtyInList.contains(item);
        DonationItem itemFound = qtyInList.getEntry(index + 1);

        do {
            try {

                System.out.println("[ " + itemInfo.getItemName() + " ] Quantity remaining : " + itemInfo.getQuantity());
                System.out.println("[ " + remainInfo.getItemName() + " ] Quantity requested : " + (remainInfo.getQuantity() - itemFound.getQuantity()));

                System.out.print("Enter quantity required: ");
                qty = new Scanner(System.in).nextInt();

                itemRemainCheck = (qty >= 0 && qty <= itemInfo.getQuantity());
                itemRequestCheck = (qty >= 0 && qty <= (remainInfo.getQuantity() - itemFound.getQuantity()));

                if (itemRemainCheck && itemRequestCheck) {
                    int deduct = control.Main.itemList.getEntry(index + 1).getQuantity() - qty;
                    control.Main.itemList.getEntry(index + 1).setQuantity(deduct);
                }

                if (!itemRemainCheck) {
                    System.err.println("Error: Quantity exceeds the available stock.");
                } else if (!itemRequestCheck) {
                    System.err.println("Error: Quantity exceeds the requested amount.");
                }

            } catch (InputMismatchException ex) {
                qty = -1;
            }
        } while (!itemRemainCheck || !itemRequestCheck);

        System.out.println();

        return qty;
    }

    private String generateDistributionID() {
        int lastID = control.Main.distributions.getNumberOfEntries();
        int newIDNumber = lastID + 1;

        return String.format("DIT%04d", newIDNumber);
    }

    public void updateDistribution() {
        ui.printDistributionDetails(listDistribute());
        String distributionID = ui.inputDistributionID(); // Get the distribution ID from the user

        // Find the existing distribution
        Distribution distribution = findDistributionByID(distributionID);
        if (distribution == null) {
            System.out.println("Error: Distribution not found. Please enter a valid distribution ID.");
            return; // Exit if distribution not found
        }

        boolean continueUpdate = true;

        while (continueUpdate) {
            int updateChoice = 0;
            try {
                updateChoice = ui.selectUpdateOption(); // Option to update items, donee, or status
            } catch (InputMismatchException ex) {
                System.err.println("Invalid input for update selection.");
                continue; // Retry the loop for a valid input
            }

            switch (updateChoice) {
                case 0:
                    continueUpdate = false; // Exit the update loop
                    break;
                case 1:
                    // Update items
                    updateItems(distribution);
                    break;
                case 2:
                    // Update donee
                    updateDonee(distribution);
                    break;
                case 3:
                    // Update status
                    updateStatus(distribution);
                    break;
                default:
                    System.err.println("Invalid update choice.");
                    break;
            }

            if (continueUpdate) {
                Character decision;
                do {
                    decision = Character.toUpperCase(ui.updateConfirmation());

                    if (decision == 'Y') {
                        continueUpdate = true; // Continue updating
                    } else if (decision == 'N') {
                        continueUpdate = false; // Exit update
//                        finalizeUpdate(distribution); // Save changes
                    } else {
                        System.err.println("Invalid input. Please enter 'Y' to continue or 'N' to exit.");
                    }
                } while (decision != 'Y' && decision != 'N'); // Repeat prompt if input is invalid
            }
        }

        System.out.println("Distribution updated successfully.");
    }

    private void updateItems(Distribution distribution) {
        ListInterface<DonationItem> newItems = new SortedArrayList<>();

        double cash = 0.0;
        boolean continueDistribute = true;
        boolean isItemDistributePossible = true;
        while (continueDistribute) {
            int categoryChoice = 0;
            try {
                categoryChoice = ui.itemCategorySelection();
            } catch (InputMismatchException ex) {
                System.err.println("Invalid input for category selection.");
                continue; // Retry the loop for a valid input
            }

            switch (categoryChoice) {
                case 0:
                    isItemDistributePossible = false;
                    continueDistribute = false;
                    break;
                case 1:
                    // Handle Food category
                    if (!handleItems("Food", newItems, distribution.getDonee())) {
                        return; // Exit if distribution is cancelled
                    }
                    break;
                case 2:
                    // Handle Furniture category
                    if (!handleItems("Furniture", newItems, distribution.getDonee())) {
                        return; // Exit if distribution is cancelled
                    }
                    break;
                case 3:
                    // Handle cash donation
                    cash += inputCash(cash);
                    break;
                default:
                    System.err.println("Invalid category choice.");
                    break;
            }

            // Prompt user to decide if they want to continue or finalize
            if (isItemDistributePossible) {
                Character decision;
                do {
                    decision = Character.toUpperCase(ui.distributionComfirmation());

                    if (decision == 'Y') {
                        continueDistribute = true; // Continue distributing items
                    } else if (decision == 'N') {
                        continueDistribute = false; // Finalize distribution
                        finalizeDistributionItemsUpdate(distribution, newItems, cash, distribution.getDonee());
                    } else {
                        System.err.println("Invalid input. Please enter 'Y' to continue or 'N' to finalize.");
                    }
                } while (decision != 'Y' && decision != 'N'); // Repeat prompt if input is invalid
            }
        }

    }

    private void finalizeDistributionItemsUpdate(Distribution distribution, ListInterface<DonationItem> newItems, double cash, Donee theOne) {
        if (newItems.getNumberOfEntries() > 0 || cash > 0) {
            ListInterface<Donation> sortedDistribution = new SortedArrayList<>();
            Donation donationDistribute = new Donation(newItems, cash);
            sortedDistribution.add(donationDistribute);

            Distribution updateDistribution = distribution;
            control.Main.distributions.remove(distribution);
            Distribution distributionUpdate = new Distribution(updateDistribution.getDistributionID(), "Delivering", sortedDistribution, theOne);
            control.Main.distributions.add(distributionUpdate);
        }
    }

// Method to update donee in the distribution
    private void updateDonee(Distribution distribution) {
        Donee newDonee;
        do {
            DisplayDoneeList();
            newDonee = SelectDoneeById(ui.inputDoneeID());

            if (newDonee == null) {
                System.out.println("Error: No such Donee. Please select a valid donee.");
            } else {
                distribution.setDonee(newDonee);
                distribution.setDistributionStatus("delivering");
            }
        } while (newDonee == null); // Repeat if donee is invalid
    }

// Method to update the status of the distribution
    private void updateStatus(Distribution distribution) {
        System.out.println("Current status: " + distribution.getDistributionStatus());
        System.out.println("1. Delivering");
        System.out.println("2. delivered");
        int statusChoice = ui.selectStatus(); // Get new status choice

        switch (statusChoice) {
            case 1:
                distribution.setDistributionStatus("delivering");
                break;
            case 2:
                distribution.setDistributionStatus("delivered");
                break;
            default:
                System.err.println("Invalid status choice.");
                break;
        }
    }

    private Distribution findDistributionByID(String distributionID) {
        String idPattern = "^DIT\\d{4}$";

        if (distributionID == null || !distributionID.matches(idPattern)) {
            System.out.println("Error: Invalid ID format. Please enter a valid ID in the format of DITxxxx.");
            return null;
        }

        Distribution searchKey = new Distribution(distributionID, null, null, null, null);
        int index = control.Main.distributions.binarySearch(searchKey);
        if (index >= 0) {
            return control.Main.distributions.getEntry(index + 1);
        }

        return null;
    }

    public String getAllDistributions() {
        StringBuilder outputStr = new StringBuilder();
        for (int i = 0; i <= control.Main.distributions.getNumberOfEntries(); i++) {
            outputStr.append(control.Main.distributions.getEntry(i)).append("\n");
        }
        return outputStr.toString();
    }

    public void removeDistribution() {
        if (control.Main.distributions.isEmpty()) {
            System.out.println("No distributions available to remove.");
            return;
        }

        ui.printDistributionDetails(listDistribute());

        String distributionID = ui.inputDistributionID();

        Distribution distribution = findDistributionByID(distributionID);

        if (distribution != null) {
            char confirm = Character.toUpperCase(ui.removeComfirmation());

            if (confirm == 'Y') {
                control.Main.distributions.remove(distribution);
                MessageUI.distributionDeleteSuccess();
            } else {
                System.out.println("Removal canceled.");
            }
        } else {
            MessageUI.distributionNotFound();
        }
    }

//    public ListInterface<Donee> itemRequest() {
//
//        ListInterface<Donee> requestDoneeList = new SortedArrayList<>();
//
//        for (int j = 1; j <= control.Main.donee.getNumberOfEntries(); j++) {
//            double cash = 0;
//
//            ListInterface<DonationItem> requestItemList = control.Main.donationItemInitializer.DonationItemZeroInitializer();
//
//            for (int i = 1; i <= control.Main.request.getNumberOfEntries(); i++) {
//                if (control.Main.donee.getEntry(j).getId().equals(control.Main.request.getEntry(i).getId())) {
//
//                    for (int k = 1; k <= control.Main.request.getEntry(i).getRequestList().getDonateItem().getNumberOfEntries(); k++) {
//
//                        int index = requestItemList.contains(control.Main.request.getEntry(i).getRequestList().getDonateItem().getEntry(k));
//                        requestItemList.getEntry(index + 1).setQuantity(requestItemList.getEntry(index + 1).getQuantity()
//                                + control.Main.request.getEntry(i).getRequestList().getDonateItem().getEntry(k).getQuantity());
//
//                    }
//                    cash += control.Main.request.getEntry(i).getRequestList().getCash();
//                }
//            }
//            Donation donationReqeust = new Donation(requestItemList, cash);
//
//            Donee requestDonee = new Donee(control.Main.donee.getEntry(j).getId(), control.Main.donee.getEntry(j).getCategory(), control.Main.donee.getEntry(j).getName(), control.Main.donee.getEntry(j).getPhoneNo(), control.Main.donee.getEntry(j).getEmail(), donationReqeust);
//            requestDoneeList.add(requestDonee);
//        }
//
//        return requestDoneeList;
//
//    }
    public ListInterface<Donee> requestRemain(ListInterface<Donee> requestDoneeList, ListInterface<Distribution> distributeDoneeList) {

        ListInterface<Donee> remainDoneeList = new SortedArrayList<>();

        for (int j = 1; j <= requestDoneeList.getNumberOfEntries(); j++) {
            Integer remain = 0;
            double cash = 0;

            ListInterface<DonationItem> remainItemList = control.Main.donationItemInitializer.DonationItemZeroInitializer();

            for (int i = 1; i <= distributeDoneeList.getNumberOfEntries(); i++) {
                if (requestDoneeList.getEntry(j).getId().equals(distributeDoneeList.getEntry(i).getDonee().getId())) {

                    for (int k = 1; k <= distributeDoneeList.getEntry(j).getAssignedItems().getEntry(1).getDonateItem().getNumberOfEntries(); k++) {

                        int index = remainItemList.contains(distributeDoneeList.getEntry(j).getAssignedItems().getEntry(1).getDonateItem().getEntry(k));
                        Integer request = requestDoneeList.getEntry(j).getRequestList().getDonateItem().getEntry(k).getQuantity();
                        Integer distribute = distributeDoneeList.getEntry(i).getAssignedItems().getEntry(1).getDonateItem().getEntry(k).getQuantity();

                        remain = request - distribute;

                        remainItemList.getEntry(index + 1).setQuantity(remain);

                    }

                    double requestCash = requestDoneeList.getEntry(j).getRequestList().getCash();
                    double distributeCash = distributeDoneeList.getEntry(i).getAssignedItems().getEntry(1).getCash();
                    cash = requestCash - distributeCash;

                }
            }

            Donation donationReqeust = new Donation(remainItemList, cash);

            Donee remainDonee = new Donee(requestDoneeList.getEntry(j).getId(), control.Main.donee.getEntry(j).getCategory(), control.Main.donee.getEntry(j).getName(), control.Main.donee.getEntry(j).getPhoneNo(), control.Main.donee.getEntry(j).getEmail(), donationReqeust);
            remainDoneeList.add(remainDonee);
        }

        return remainDoneeList;
    }

    public ListInterface<Distribution> itemDistribute() {

        ListInterface<Distribution> distributeDoneeList = new SortedArrayList<>();

        for (int j = 1; j <= control.Main.donee.getNumberOfEntries(); j++) {
            double cash = 0;

            ListInterface<DonationItem> distributeItemList = control.Main.donationItemInitializer.DonationItemZeroInitializer();
            ListInterface<Donation> sortedDonationDistribute = new SortedArrayList<>();

            for (int i = 1; i <= control.Main.distributions.getNumberOfEntries(); i++) {
                if (control.Main.donee.getEntry(j).getId().equals(control.Main.distributions.getEntry(i).getDonee().getId())) {

                    for (int k = 1; k <= control.Main.distributions.getEntry(i).getAssignedItems().getEntry(1).getDonateItem().getNumberOfEntries(); k++) {

                        int index = distributeItemList.contains(control.Main.distributions.getEntry(i).getAssignedItems().getEntry(1).getDonateItem().getEntry(k));
                        distributeItemList.getEntry(index + 1).setQuantity(distributeItemList.getEntry(index + 1).getQuantity()
                                + control.Main.distributions.getEntry(i).getAssignedItems().getEntry(1).getDonateItem().getEntry(k).getQuantity());

                    }
                    cash += control.Main.distributions.getEntry(i).getAssignedItems().getEntry(1).getCash();

                }
            }

            Donation donationReqeust = new Donation(distributeItemList, cash);
            sortedDonationDistribute.add(donationReqeust);

            Distribution distributeDonee = new Distribution("", "", sortedDonationDistribute, control.Main.donee.getEntry(j));
            distributeDoneeList.add(distributeDonee);
        }

        return distributeDoneeList;
    }

    public ListInterface<Distribution> listDistribute() {

        ListInterface<Distribution> sumOfDistributeList = new SortedArrayList<>();

        double cash = 0;

        for (int i = 1; i <= control.Main.distributions.getNumberOfEntries(); i++) {
            cash = 0;
            ListInterface<DonationItem> distributeItemList = control.Main.donationItemInitializer.DonationItemZeroInitializer();

            for (int k = 1; k <= control.Main.distributions.getEntry(i).getAssignedItems().getEntry(1).getDonateItem().getNumberOfEntries(); k++) {
                int index = distributeItemList.contains(control.Main.distributions.getEntry(i).getAssignedItems().getEntry(1).getDonateItem().getEntry(k));
                distributeItemList.getEntry(index + 1).setQuantity(distributeItemList.getEntry(index + 1).getQuantity()
                        + control.Main.distributions.getEntry(i).getAssignedItems().getEntry(1).getDonateItem().getEntry(k).getQuantity());

            }
            cash += control.Main.distributions.getEntry(i).getAssignedItems().getEntry(1).getCash();

            ListInterface<Donation> sortedDonationDistribute = new SortedArrayList<>();
            Donation donationReqeust = new Donation(distributeItemList, cash);
            sortedDonationDistribute.add(donationReqeust);

            Distribution distribute = new Distribution(control.Main.distributions.getEntry(i).getDistributionID(), control.Main.distributions.getEntry(i).getDistributionStatus(), sortedDonationDistribute, control.Main.distributions.getEntry(i).getDonee());
            sumOfDistributeList.add(distribute);
        }

        return sumOfDistributeList;
    }
    
    public Donation SumUp(){
         double totalCashDistributed = 0.0;

        ListInterface<DonationItem> allItemsDistributed = control.Main.donationItemInitializer.DonationItemZeroInitializer();

        for (int i = 1; i < control.Main.distributions.getNumberOfEntries(); i++) {
            Distribution distribution = control.Main.distributions.getEntry(i);
            totalCashDistributed += distribution.getAssignedItems().getEntry(1).getCash();

            ListInterface<DonationItem> currentItems = distribution.getAssignedItems().getEntry(1).getDonateItem();

            for (int j = 1; j < currentItems.getNumberOfEntries(); j++) {
                DonationItem currentItem = currentItems.getEntry(j);

                for (int k = 1; k < allItemsDistributed.getNumberOfEntries(); k++) {
                    DonationItem existingItem = allItemsDistributed.getEntry(k);
                    if (existingItem.getItemName().equals(currentItem.getItemName())) {
                        existingItem.setQuantity(existingItem.getQuantity() + currentItem.getQuantity());
                        break; 
                    }
                }
            }
        }
        
        return new Donation(allItemsDistributed, totalCashDistributed);
    }
    
    
    public static void main(String[] args) {

        DistributionControl distributionControl = new DistributionControl();
        distributionControl.runDistributionManagement();

    }
}
