/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import adt.SortedArrayList;
import entity.*;
import adt.ListInterface;

/**
 *
 * @author 60116
 */
public class DoneeInitialize {

    public ListInterface<Donee> DoneeInitialize() {

        ListInterface<DonationItem> requestIndividual1 = new SortedArrayList<>();
        requestIndividual1.add(new DonationItem("I0001", "Table", "Furnitures", 1));  
        requestIndividual1.add(new DonationItem("I0002", "Chair", "Furnitures", 3));  
        requestIndividual1.add(new DonationItem("I0003", "Bed", "Furnitures", 0));    
        requestIndividual1.add(new DonationItem("I0004", "Cabinet", "Furnitures", 1)); 
        requestIndividual1.add(new DonationItem("I0005", "Bread", "Food", 3));   
        requestIndividual1.add(new DonationItem("I0006", "Biscuit", "Food", 5));  
        requestIndividual1.add(new DonationItem("I0007", "Rice", "Food", 1));     
        requestIndividual1.add(new DonationItem("I0008", "Noodle", "Food", 2));   

        ListInterface<DonationItem> requestIndividual2 = new SortedArrayList<>();
        requestIndividual2.add(new DonationItem("I0001", "Table", "Furnitures", 0));  
        requestIndividual2.add(new DonationItem("I0002", "Chair", "Furnitures", 1));  
        requestIndividual2.add(new DonationItem("I0003", "Bed", "Furnitures", 2));    
        requestIndividual2.add(new DonationItem("I0004", "Cabinet", "Furnitures", 0)); 
        requestIndividual2.add(new DonationItem("I0005", "Bread", "Food", 6));   
        requestIndividual2.add(new DonationItem("I0006", "Biscuit", "Food", 2));  
        requestIndividual2.add(new DonationItem("I0007", "Rice", "Food", 0));     
        requestIndividual2.add(new DonationItem("I0008", "Noodle", "Food", 7));    

        ListInterface<DonationItem> requestOrganisation1 = new SortedArrayList<>();
        requestOrganisation1.add(new DonationItem("I0001", "Table", "Furnitures", 150));  
        requestOrganisation1.add(new DonationItem("I0002", "Chair", "Furnitures", 230));  
        requestOrganisation1.add(new DonationItem("I0003", "Bed", "Furnitures", 78));   
        requestOrganisation1.add(new DonationItem("I0004", "Cabinet", "Furnitures", 56)); 
        requestOrganisation1.add(new DonationItem("I0005", "Bread", "Food", 120));   
        requestOrganisation1.add(new DonationItem("I0006", "Biscuit", "Food", 211));  
        requestOrganisation1.add(new DonationItem("I0007", "Rice", "Food", 163));     
        requestOrganisation1.add(new DonationItem("I0008", "Noodle", "Food", 89));    

        ListInterface<DonationItem> requestOrganisation2 = new SortedArrayList<>();
        requestOrganisation2.add(new DonationItem("I0001", "Table", "Furnitures", 80));  
        requestOrganisation2.add(new DonationItem("I0002", "Chair", "Furnitures", 135));  
        requestOrganisation2.add(new DonationItem("I0003", "Bed", "Furnitures", 67));    
        requestOrganisation2.add(new DonationItem("I0004", "Cabinet", "Furnitures", 123)); 
        requestOrganisation2.add(new DonationItem("I0005", "Bread", "Food", 90));   
        requestOrganisation2.add(new DonationItem("I0006", "Biscuit", "Food", 91));  
        requestOrganisation2.add(new DonationItem("I0007", "Rice", "Food", 250));     
        requestOrganisation2.add(new DonationItem("I0008", "Noodle", "Food", 321));   

        ListInterface<DonationItem> requestFamily1 = new SortedArrayList<>();
        requestFamily1.add(new DonationItem("I0001", "Table", "Furnitures", 8)); 
        requestFamily1.add(new DonationItem("I0002", "Chair", "Furnitures", 6));  
        requestFamily1.add(new DonationItem("I0003", "Bed", "Furnitures", 4));   
        requestFamily1.add(new DonationItem("I0004", "Cabinet", "Furnitures", 2)); 
        requestFamily1.add(new DonationItem("I0005", "Bread", "Food", 15));  
        requestFamily1.add(new DonationItem("I0006", "Biscuit", "Food", 7));  
        requestFamily1.add(new DonationItem("I0007", "Rice", "Food", 5));     
        requestFamily1.add(new DonationItem("I0008", "Noodle", "Food", 3));  

        ListInterface<DonationItem> requestFamily2 = new SortedArrayList<>();
        requestFamily2.add(new DonationItem("I0001", "Table", "Furnitures", 3));  
        requestFamily2.add(new DonationItem("I0002", "Chair", "Furnitures", 7));  
        requestFamily2.add(new DonationItem("I0003", "Bed", "Furnitures", 2));   
        requestFamily2.add(new DonationItem("I0004", "Cabinet", "Furnitures", 3)); 
        requestFamily2.add(new DonationItem("I0005", "Bread", "Food", 17));   
        requestFamily2.add(new DonationItem("I0006", "Biscuit", "Food", 20));  
        requestFamily2.add(new DonationItem("I0007", "Rice", "Food", 6));    
        requestFamily2.add(new DonationItem("I0008", "Noodle", "Food", 7));   

        Donation Individual1 = new Donation(requestIndividual1, 300);
        Donation Individual2 = new Donation(requestIndividual2, 100);
        Donation Organisation1 = new Donation(requestOrganisation1, 7800);
        Donation Organisation2 = new Donation(requestOrganisation2, 5600);
        Donation Family1 = new Donation(requestFamily1, 5600);
        Donation Family2 = new Donation(requestFamily2, 5600);

        ListInterface<Donee> doneeList = new SortedArrayList<>();

        doneeList.add(new Donee("DNE0001", "Alice Green", "Individual", "alice.green@example.com", "1234567890", Individual1));
        doneeList.add(new Donee("DNE0002", "Bob Smith", "Family", "bob.smith@example.com", "9876543210", Family1));
        doneeList.add(new Donee("DNE0003", "Helping Hands", "Organization", "contact@helpinghands.org", "5551234567", Organisation1));
        doneeList.add(new Donee("DNE0004", "John Doe", "Individual", "john.doe@example.com", "4445678901", Individual2));
        doneeList.add(new Donee("DNE0005", "The Support Group", "Organization", "info@supportgroup.com", "1239876543", Organisation2));
        doneeList.add(new Donee("DNE0006", "Mary Johnson", "Individual", "mary.johnson@example.com", "7890123456", Individual2));
        doneeList.add(new Donee("DNE0007", "The Brown Family", "Family", "brown.family@example.com", "7778889990", Family2));
        doneeList.add(new Donee("DNE0008", "Safe Haven", "Organization", "contact@safehaven.org", "3216549870", Organisation1));
        doneeList.add(new Donee("DNE0009", "Jane Parker", "Individual", "jane.parker@example.com", "1597534568", Individual1));
        doneeList.add(new Donee("DNE0010", "The Blue Family", "Family", "blue.family@example.com", "6543210987", Family2));

        doneeList.add(new Donee("DNE0011", "Green Earth", "Organization", "info@greenearth.org", "7896543210", Organisation1));
        doneeList.add(new Donee("DNE0012", "Tom Hardy", "Individual", "tom.hardy@example.com", "8523697410", Individual2));
        doneeList.add(new Donee("DNE0013", "Unity Group", "Organization", "contact@unitygroup.org", "7418529630", Organisation2));
        doneeList.add(new Donee("DNE0014", "Sara Lee", "Individual", "sara.lee@example.com", "9632587410", Individual1));
        doneeList.add(new Donee("DNE0015", "The White Family", "Family", "white.family@example.com", "1472583690", Family1));
        doneeList.add(new Donee("DNE0016", "Relief Network", "Organization", "info@reliefnetwork.org", "7539514562", Organisation1));
        doneeList.add(new Donee("DNE0017", "Chris Evans", "Individual", "chris.evans@example.com", "9517538524", Individual1));
        doneeList.add(new Donee("DNE0018", "The Clark Family", "Family", "clark.family@example.com", "1237896540", Family2));
        doneeList.add(new Donee("DNE0019", "Hope Foundation", "Organization", "contact@hopefoundation.org", "9637412580", Organisation2));
        doneeList.add(new Donee("DNE0020", "Emily Watson", "Individual", "emily.watson@example.com", "4567890123", Individual2));

        doneeList.add(new Donee("DNE0021", "The Thompson Family", "Family", "thompson.family@example.com", "8521479630", Family1));
        doneeList.add(new Donee("DNE0022", "Bright Future", "Organization", "info@brightfuture.org", "1598647532", Organisation1));
        doneeList.add(new Donee("DNE0023", "James Bond", "Individual", "james.bond@example.com", "7894561230", Individual1));

        return doneeList;
    }
}
