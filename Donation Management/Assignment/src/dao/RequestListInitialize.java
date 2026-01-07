/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import adt.SortedArrayList;
import entity.DonationItem;
import entity.Donation;
import entity.Donee;
import java.util.Date;
import adt.ListInterface;

/**
 *
 * @author 60116
 */
public class RequestListInitialize {

    public ListInterface<Donee> RequestListInitialize() {
        ListInterface<Donation> emptyRequestItem = new SortedArrayList<>();

        ListInterface<Donee> requestList = new SortedArrayList<>();


// Sample request items for Donee 1
ListInterface<DonationItem> requestItemsIndividual = new SortedArrayList<>();
requestItemsIndividual.add(new DonationItem("I0001", "Bread", "Food", 200));   // Requested Bread
requestItemsIndividual.add(new DonationItem("I0002", "Biscuit", "Food", 300));  // Requested Biscuit
requestItemsIndividual.add(new DonationItem("I0003", "Rice", "Food", 100));     // Requested Rice
requestItemsIndividual.add(new DonationItem("I0004", "Noodle", "Food", 300));    // Requested Noodle
requestItemsIndividual.add(new DonationItem("I0005", "Table", "Furnitures", 500));  // Requested Tables
requestItemsIndividual.add(new DonationItem("I0006", "Chair", "Furnitures", 700));  // Requested Chairs
requestItemsIndividual.add(new DonationItem("I0007", "Bed", "Furnitures", 100));    // Requested Beds
requestItemsIndividual.add(new DonationItem("I0008", "Cabinet", "Furnitures", 400));

// Sample request items for Donee 2
ListInterface<DonationItem> requestItemsFamily = new SortedArrayList<>();
requestItemsFamily.add(new DonationItem("I0001", "Bread", "Food", 500));  
requestItemsFamily.add(new DonationItem("I0002", "Biscuit", "Food", 400)); 
requestItemsFamily.add(new DonationItem("I0003", "Rice", "Food", 300));     
requestItemsFamily.add(new DonationItem("I0004", "Noodle", "Food", 200));   
requestItemsFamily.add(new DonationItem("I0005", "Table", "Furnitures", 100)); 
requestItemsFamily.add(new DonationItem("I0006", "Chair", "Furnitures", 400)); 
requestItemsFamily.add(new DonationItem("I0007", "Bed", "Furnitures", 100));    
requestItemsFamily.add(new DonationItem("I0008", "Cabinet", "Furnitures", 300));

// Sample request items for Donee 3
ListInterface<DonationItem> requestItemsOrganization = new SortedArrayList<>();
requestItemsOrganization.add(new DonationItem("I0001", "Bread", "Food", 300));   
requestItemsOrganization.add(new DonationItem("I0002", "Biscuit", "Food", 250));
requestItemsOrganization.add(new DonationItem("I0003", "Rice", "Food", 300));    
requestItemsOrganization.add(new DonationItem("I0004", "Noodle", "Food", 340));   
requestItemsOrganization.add(new DonationItem("I0005", "Table", "Furnitures", 420));  
requestItemsOrganization.add(new DonationItem("I0006", "Chair", "Furnitures", 140)); 
requestItemsOrganization.add(new DonationItem("I0007", "Bed", "Furnitures", 500));    
requestItemsOrganization.add(new DonationItem("I0008", "Cabinet", "Furnitures", 640));

//Somple for Donation
Donation donation1 = new Donation(requestItemsIndividual,500);
   
Donation donation2 = new Donation(requestItemsFamily,600);

Donation donation3 = new Donation(requestItemsOrganization,700); 


        requestList.add(new Donee("DNE0001", "Alice Green", "Individual", "alice.green@example.com", "1234567890",donation3));
        requestList.add(new Donee("DNE0002", "Bob Smith", "Family", "bob.smith@example.com", "9876543210", donation1));
        requestList.add(new Donee("DNE0003", "Helping Hands", "Organization", "contact@helpinghands.org", "5551234567", donation2));
        
        return requestList;
    }
}
