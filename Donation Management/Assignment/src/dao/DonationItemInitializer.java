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

public class DonationItemInitializer {

    public ListInterface<DonationItem> DonationItemInitializer() {
        ListInterface<DonationItem> dList = new SortedArrayList<>();
        dList.add(new DonationItem("I0001", "Bread", "Food", 5000));
        dList.add(new DonationItem("I0002", "Biscuit", "Food", 5000));
        dList.add(new DonationItem("I0003", "Rice", "Food", 5000));
        dList.add(new DonationItem("I0004", "Noodle", "Food", 5000));
        
        dList.add(new DonationItem("I0005", "Table", "Furnitures", 5000));
        dList.add(new DonationItem("I0006", "Chair", "Furnitures", 5000));
        dList.add(new DonationItem("I0007", "Bed", "Furnitures", 5000));
        dList.add(new DonationItem("I0008", "Cabinet", "Furnitures", 5000));
        return dList;
    }

    public ListInterface<DonationItem> DonationItemZeroInitializer() {
        ListInterface<DonationItem> dList = new SortedArrayList<>();
        dList.add(new DonationItem("I0001", "Bread", "Food", 0));
        dList.add(new DonationItem("I0002", "Biscuit", "Food", 0));
        dList.add(new DonationItem("I0003", "Rice", "Food", 0));
        dList.add(new DonationItem("I0004", "Noodle", "Food", 0));
        
        dList.add(new DonationItem("I0005", "Table", "Furnitures", 0));
        dList.add(new DonationItem("I0006", "Chair", "Furnitures", 0));
        dList.add(new DonationItem("I0007", "Bed", "Furnitures", 0));
        dList.add(new DonationItem("I0008", "Cabinet", "Furnitures", 0));
        return dList;
    }
}
