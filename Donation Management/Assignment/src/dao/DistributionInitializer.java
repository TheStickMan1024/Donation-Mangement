/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author User
 */
import adt.*;
import entity.*;

public class DistributionInitializer {

    public ListInterface<Distribution> initializeDistributions() {
        ListInterface<DonationItem> DistributeIndividual1 = new SortedArrayList<>();
        DistributeIndividual1.add(new DonationItem("I0001", "Bread", "Food", 0));
        DistributeIndividual1.add(new DonationItem("I0002", "Biscuit", "Food", 1));
        DistributeIndividual1.add(new DonationItem("I0003", "Rice", "Food", 0));
        DistributeIndividual1.add(new DonationItem("I0004", "Noodle", "Food", 0));

        DistributeIndividual1.add(new DonationItem("I0005", "Table", "Furnitures", 0));
        DistributeIndividual1.add(new DonationItem("I0006", "Chair", "Furnitures", 2));
        DistributeIndividual1.add(new DonationItem("I0007", "Bed", "Furnitures", 0));
        DistributeIndividual1.add(new DonationItem("I0008", "Cabinet", "Furnitures", 1));

        ListInterface<DonationItem> DistributeIndividual2 = new SortedArrayList<>();
        DistributeIndividual2.add(new DonationItem("I0001", "Bread", "Food", 0));
        DistributeIndividual2.add(new DonationItem("I0002", "Biscuit", "Food", 0));
        DistributeIndividual2.add(new DonationItem("I0003", "Rice", "Food", 2));
        DistributeIndividual2.add(new DonationItem("I0004", "Noodle", "Food", 0));

        DistributeIndividual2.add(new DonationItem("I0005", "Table", "Furnitures", 4));
        DistributeIndividual2.add(new DonationItem("I0006", "Chair", "Furnitures", 1));
        DistributeIndividual2.add(new DonationItem("I0007", "Bed", "Furnitures", 0));
        DistributeIndividual2.add(new DonationItem("I0008", "Cabinet", "Furnitures", 0));

        ListInterface<DonationItem> DistributeOrganization1 = new SortedArrayList<>();
        DistributeOrganization1.add(new DonationItem("I0001", "Bread", "Food", 50));
        DistributeOrganization1.add(new DonationItem("I0002", "Biscuit", "Food", 100));
        DistributeOrganization1.add(new DonationItem("I0003", "Rice", "Food", 20));
        DistributeOrganization1.add(new DonationItem("I0004", "Noodle", "Food", 25));

        DistributeOrganization1.add(new DonationItem("I0005", "Table", "Furnitures", 40));
        DistributeOrganization1.add(new DonationItem("I0006", "Chair", "Furnitures", 60));
        DistributeOrganization1.add(new DonationItem("I0007", "Bed", "Furnitures", 70));
        DistributeOrganization1.add(new DonationItem("I0008", "Cabinet", "Furnitures", 25));

        ListInterface<DonationItem> DistributeOrganization2 = new SortedArrayList<>();
        DistributeOrganization2.add(new DonationItem("I0001", "Bread", "Food", 30));
        DistributeOrganization2.add(new DonationItem("I0002", "Biscuit", "Food", 60));
        DistributeOrganization2.add(new DonationItem("I0003", "Rice", "Food", 30));
        DistributeOrganization2.add(new DonationItem("I0004", "Noodle", "Food", 55));

        DistributeOrganization2.add(new DonationItem("I0005", "Table", "Furnitures", 52));
        DistributeOrganization2.add(new DonationItem("I0006", "Chair", "Furnitures", 40));
        DistributeOrganization2.add(new DonationItem("I0007", "Bed", "Furnitures", 43));
        DistributeOrganization2.add(new DonationItem("I0008", "Cabinet", "Furnitures", 152));

        ListInterface<DonationItem> DistributeFamily1 = new SortedArrayList<>();
        DistributeFamily1.add(new DonationItem("I0001", "Bread", "Food", 2));
        DistributeFamily1.add(new DonationItem("I0002", "Biscuit", "Food", 3));
        DistributeFamily1.add(new DonationItem("I0003", "Rice", "Food", 1));
        DistributeFamily1.add(new DonationItem("I0004", "Noodle", "Food", 0));

        DistributeFamily1.add(new DonationItem("I0005", "Table", "Furnitures", 4));
        DistributeFamily1.add(new DonationItem("I0006", "Chair", "Furnitures", 3));
        DistributeFamily1.add(new DonationItem("I0007", "Bed", "Furnitures", 1));
        DistributeFamily1.add(new DonationItem("I0008", "Cabinet", "Furnitures", 2));

        ListInterface<DonationItem> DistributeFamily2 = new SortedArrayList<>();
        DistributeFamily2.add(new DonationItem("I0001", "Bread", "Food", 2));
        DistributeFamily2.add(new DonationItem("I0002", "Biscuit", "Food", 3));
        DistributeFamily2.add(new DonationItem("I0003", "Rice", "Food", 1));
        DistributeFamily2.add(new DonationItem("I0004", "Noodle", "Food", 0));

        DistributeFamily2.add(new DonationItem("I0005", "Table", "Furnitures", 8));
        DistributeFamily2.add(new DonationItem("I0006", "Chair", "Furnitures", 10));
        DistributeFamily2.add(new DonationItem("I0007", "Bed", "Furnitures", 1));
        DistributeFamily2.add(new DonationItem("I0008", "Cabinet", "Furnitures", 2));

        ListInterface<Donation> IndividualDonationList1 = new SortedArrayList<>();
        IndividualDonationList1.add(new Donation(DistributeIndividual1, 500));
        
        ListInterface<Donation> IndividualDonationList2 = new SortedArrayList<>();
        IndividualDonationList2.add(new Donation(DistributeIndividual2, 600));
        
        ListInterface<Donation> OrganizationDonationList1 = new SortedArrayList<>();
        OrganizationDonationList1.add(new Donation(DistributeOrganization1, 0));
        
        ListInterface<Donation> OrganizationDonationList2 = new SortedArrayList<>();
        OrganizationDonationList2.add(new Donation(DistributeOrganization2, 400));
        
        ListInterface<Donation> FamilyDonationList1 = new SortedArrayList<>();
        FamilyDonationList1.add(new Donation(DistributeFamily1, 100));
        
        ListInterface<Donation> FamilyDonationList2 = new SortedArrayList<>();
        FamilyDonationList2.add(new Donation(DistributeFamily2, 100));

        ListInterface<Distribution> dList = new SortedArrayList<>();
        ListInterface<Donee> DoneeList = control.Main.donee;
        dList.add(new Distribution("DIT0001", "delivering", IndividualDonationList1, DoneeList.getEntry(1)));
        dList.add(new Distribution("DIT0002", "delivering", FamilyDonationList2, DoneeList.getEntry(2)));
        dList.add(new Distribution("DIT0003", "delivering", OrganizationDonationList1, DoneeList.getEntry(3)));
        dList.add(new Distribution("DIT0004", "delivering", IndividualDonationList2, DoneeList.getEntry(4)));
        dList.add(new Distribution("DIT0005", "delivering", OrganizationDonationList2, DoneeList.getEntry(5)));
        dList.add(new Distribution("DIT0006", "delivering", IndividualDonationList2, DoneeList.getEntry(6)));
        dList.add(new Distribution("DIT0007", "delivering", FamilyDonationList2, DoneeList.getEntry(7)));
        dList.add(new Distribution("DIT0008", "delivering", OrganizationDonationList1, DoneeList.getEntry(8)));
        dList.add(new Distribution("DIT0009", "delivering", IndividualDonationList1, DoneeList.getEntry(9)));
        dList.add(new Distribution("DIT0010", "delivering", FamilyDonationList2, DoneeList.getEntry(10)));
        dList.add(new Distribution("DIT0011", "delivered", OrganizationDonationList1, DoneeList.getEntry(11)));
        dList.add(new Distribution("DIT0012", "delivered", IndividualDonationList2, DoneeList.getEntry(12)));
        dList.add(new Distribution("DIT0013", "delivered", OrganizationDonationList2, DoneeList.getEntry(13)));
        dList.add(new Distribution("DIT0014", "delivered", IndividualDonationList1, DoneeList.getEntry(14)));
        dList.add(new Distribution("DIT0015", "delivered", FamilyDonationList1, DoneeList.getEntry(15)));
        dList.add(new Distribution("DIT0016", "delivered", OrganizationDonationList1, DoneeList.getEntry(16)));
        dList.add(new Distribution("DIT0017", "delivered", IndividualDonationList1, DoneeList.getEntry(17)));
        dList.add(new Distribution("DIT0018", "delivered", FamilyDonationList2, DoneeList.getEntry(18)));
        dList.add(new Distribution("DIT0019", "delivered", OrganizationDonationList2, DoneeList.getEntry(19)));
        dList.add(new Distribution("DIT0020", "delivered", IndividualDonationList2, DoneeList.getEntry(20)));

        return dList;
    }
}
