/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import adt.SortedArrayList;
import java.io.Serializable;
import java.util.Objects;
import adt.ListInterface;

/**
 *
 * @author User
 */
public class Distribution implements Comparable<Distribution>, Serializable {

    private String distributionID;
    private String distributionStatus;
    private Donee donee;
    private ListInterface<DonationItem> itemList;
    private ListInterface<Donation> assignedItems;

    public Distribution(String distributionID, String distributionStatus, ListInterface<Donation> assignedItems, Donee donee) {
        this.distributionID = distributionID;
        this.distributionStatus = distributionStatus;
        this.assignedItems = assignedItems;
        this.donee = donee;
    }

        public Distribution(String distributionId, Donee donee, ListInterface<DonationItem> itemList, ListInterface<Donation> assignedItem, String distributionStatus) {
        this.distributionID = distributionId;
        this.donee = donee;
        this.itemList = itemList;
        this.assignedItems = assignedItem;
        this.distributionStatus = distributionStatus;
    }
    
    public String getDistributionID() {
        return distributionID;
    }

    public String getDistributionStatus() {
        return distributionStatus;
    }

    public Donee getDonee() {
        return donee;
    }

    public void setDistributionID(String distributionID) {
        this.distributionID = distributionID;
    }

    public void setDistributionStatus(String distributionStatus) {
        this.distributionStatus = distributionStatus;
    }

    public void setDonee(Donee donee) {
        this.donee = donee;
    }

    public ListInterface<Donation> getAssignedItems() {
        return assignedItems;
    }

    public void setAssignedItems(ListInterface<Donation> assignedItems) {
        this.assignedItems = assignedItems;
    }

    public ListInterface<DonationItem> getItemList() {
        return itemList;
    }

    public void setItemList(ListInterface<DonationItem> itemList) {
        this.itemList = itemList;
    }
    
    

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

   @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Distribution other = (Distribution) obj;
        
        if (Objects.equals(this.distributionID, other.distributionID)) {
            return true;
        } 
        return Objects.equals(this.donee, other.donee);
    }

     @Override
    public int compareTo(Distribution d) {
        if(this.distributionID.compareTo(d.distributionID) > 0){
            return 1;
        } else if (this.distributionID.equals(d.distributionID)) {
            return 0;   
        }else {
            return -1;
        }
    }

    @Override
    public String toString() {
        return "Distribution{" + "distributionID=" + distributionID + ", distributionStatus=" + distributionStatus + ", donee=" + donee + ", assignedItems=" + assignedItems + '}';
    }
    
    
}
