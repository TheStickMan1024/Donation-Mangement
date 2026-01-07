/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import adt.SortedArrayList;
import entity.Donation;
import entity.DonationItem;
import entity.Donor;
import adt.ListInterface;

/**
 *
 * @author User
 */
public class DonorInitializer {

    public ListInterface<DonationItem> DonationItemInitializer() {
        ListInterface<DonationItem> dList = new SortedArrayList<>();
        dList.add(new DonationItem("I0001", "Bread", "Food", 50));
        dList.add(new DonationItem("I0002", "Biscuit", "Food", 60));
        dList.add(new DonationItem("I0003", "Rice", "Food", 70));
        dList.add(new DonationItem("I0004", "Noodle", "Food", 80));

        dList.add(new DonationItem("I0005", "Table", "Furnitures", 60));
        dList.add(new DonationItem("I0005", "Chair", "Furnitures", 40));
        dList.add(new DonationItem("I0005", "Bed", "Furnitures", 50));
        dList.add(new DonationItem("I0005", "Cabinet", "Furnitures", 60));
        return dList;
    }

    public ListInterface<Donation> initializeDonateItem() {
        ListInterface<Donation> dList = new SortedArrayList<>();
        dList.add(new Donation(DonationItemInitializer(), 5000));
        return dList;
    }

    public ListInterface<Donor> intitializeDonor() {//individual. organization, government
        ListInterface<Donor> dList = new SortedArrayList<>();
        dList.add(new Donor("DNR0001", "Michelle", "Individual", "01111234568", "michelle@abc.com", 5, initializeDonateItem()));
        dList.add(new Donor("DNR0002", "Sunny Sendirian berhad", "Organization", "03215654884", "sunny@abc.com", 6, initializeDonateItem()));
        dList.add(new Donor("DNR0003", "Black Family", "Family", "0136549874", "black@abc.com", 9, initializeDonateItem()));
        dList.add(new Donor("DNR0004", "John Doe", "Individual", "0123456789", "john@abc.com", 4, initializeDonateItem()));
        dList.add(new Donor("DNR0005", "Green Technologies", "Organization", "0321122334", "green@abc.com", 7, initializeDonateItem()));
        dList.add(new Donor("DNR0006", "Johnson Family", "Family", "0145671234", "johnson@abc.com", 3, initializeDonateItem()));
        dList.add(new Donor("DNR0007", "Sarah Lee", "Individual", "0178934567", "sarah@abc.com", 10, initializeDonateItem()));
        dList.add(new Donor("DNR0008", "Tech Innovators Ltd.", "Organization", "0356789123", "tech@abc.com", 8, initializeDonateItem()));
        dList.add(new Donor("DNR0009", "Nguyen Family", "Family", "0198765432", "nguyen@abc.com", 5, initializeDonateItem()));
        dList.add(new Donor("DNR0010", "Jessica Smith", "Individual", "0182345678", "jessica@abc.com", 2, initializeDonateItem()));
        dList.add(new Donor("DNR0011", "Creative Solutions", "Organization", "0331122233", "creative@abc.com", 11, initializeDonateItem()));
        dList.add(new Donor("DNR0012", "Ali Family", "Family", "0167890123", "ali@abc.com", 7, initializeDonateItem()));
        dList.add(new Donor("DNR0013", "Mark Chan", "Individual", "0179876543", "mark@abc.com", 6, initializeDonateItem()));
        dList.add(new Donor("DNR0014", "Global Enterprises", "Organization", "0398765432", "global@abc.com", 4, initializeDonateItem()));
        dList.add(new Donor("DNR0015", "Kim Family", "Family", "0123456789", "kim@abc.com", 9, initializeDonateItem()));
        dList.add(new Donor("DNR0016", "Emily Davis", "Individual", "0134567890", "emily@abc.com", 12, initializeDonateItem()));
        dList.add(new Donor("DNR0017", "Tech Pioneers", "Organization", "0387654321", "pioneers@abc.com", 5, initializeDonateItem()));
        dList.add(new Donor("DNR0018", "Garcia Family", "Family", "0145678901", "garcia@abc.com", 6, initializeDonateItem()));
        dList.add(new Donor("DNR0019", "Michael Johnson", "Individual", "0156789012", "michael@abc.com", 3, initializeDonateItem()));
        dList.add(new Donor("DNR0020", "NextGen Solutions", "Organization", "0345671234", "nextgen@abc.com", 10, initializeDonateItem()));
        dList.add(new Donor("DNR0021", "Singh Family", "Family", "0167890123", "singh@abc.com", 2, initializeDonateItem()));
        dList.add(new Donor("DNR0022", "Sophia Brown", "Individual", "0191234567", "sophia@abc.com", 8, initializeDonateItem()));
        dList.add(new Donor("DNR0023", "Innovative Works", "Organization", "0354321123", "innovative@abc.com", 7, initializeDonateItem()));
        dList.add(new Donor("DNR0024", "Ahmed Family", "Family", "0176543210", "ahmed@abc.com", 11, initializeDonateItem()));

        return dList;
    }
}
