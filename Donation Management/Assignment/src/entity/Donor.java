/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.io.Serializable;
import java.util.Objects;
import adt.ListInterface;

/**
 *
 * @author User
 */
public class Donor implements Comparable<Donor>, Serializable {

    private String donorID;
    private String donorName;
    private String donorType;
    private String donorContact;
    private String donorEmail;
    private double totalDonationAmount;
    private int donationQuantity;
    private ListInterface<Donation> donationList;

    public Donor() {
    }

    public Donor(String donorID) {
        this.donorID = donorID;
    }

    public Donor(String donorID, String donorName, String donorType, String donorContact, String donorEmail) {
        this.donorID = donorID;
        this.donorName = donorName;
        this.donorType = donorType;
        this.donorContact = donorContact;
        this.donorEmail = donorEmail;
    }

    public Donor(String donorName, String donorType, String donorContact, String donorEmail) {
        this.donorName = donorName;
        this.donorType = donorType;
        this.donorContact = donorContact;
        this.donorEmail = donorEmail;
    }
    
    public Donor(String donorID, String donorName, String donorType, String donorContact, String donorEmail, int donationFrequency, ListInterface<Donation> donationList) {
        this.donorID = donorID;
        this.donorName = donorName;
        this.donorType = donorType;
        this.donorContact = donorContact;
        this.donorEmail = donorEmail;
        this.donationQuantity = donationFrequency;
        this.donationList = donationList;
    }

    public Donor(String donorID, String donorName, String donorType, String donorContact, String donorEmail, double totalDonationAmount, int donationFrequency, ListInterface<Donation> donationList) {
        this.donorID = donorID;
        this.donorName = donorName;
        this.donorType = donorType;
        this.donorContact = donorContact;
        this.donorEmail = donorEmail;
        this.totalDonationAmount = totalDonationAmount;
        this.donationQuantity = donationFrequency;
        this.donationList = donationList;
    }

    public String getDonorID() {
        return donorID;
    }

    public void setDonorID(String donorID) {
        this.donorID = donorID;
    }

    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public String getDonorType() {
        return donorType;
    }

    public void setDonorType(String donorType) {
        this.donorType = donorType;
    }

    public String getDonorContact() {
        return donorContact;
    }

    public void setDonorContact(String donorContact) {
        this.donorContact = donorContact;
    }

    public String getDonorEmail() {
        return donorEmail;
    }

    public void setDonorEmail(String donorEmail) {
        this.donorEmail = donorEmail;
    }

    public double getTotalDonationAmount() {
        return totalDonationAmount;
    }

    public void setTotalDonationAmount(double totalDonationAmount) {
        this.totalDonationAmount = totalDonationAmount;
    }

    public int getDonationQuantity() {
        return donationQuantity;
    }

    public void setDonationQuantity(int donationQuantity) {
        this.donationQuantity = donationQuantity;
    }

    public ListInterface<Donation> getDonationList() {
        return donationList;
    }

    public void setDonationList(ListInterface<Donation> donationList) {
        this.donationList = donationList;
    }

    @Override
    public String toString() {
        return "Donor{" + "donorID=" + donorID + ", donorName=" + donorName + ", donorType=" + donorType + ", donorContact=" + donorContact + ", donorEmail=" + donorEmail + ", totalDonationAmount=" + totalDonationAmount + ", donationQuantity=" + donationQuantity + ", donationList=" + donationList + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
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
        final Donor other = (Donor) obj;
        if (Double.doubleToLongBits(this.totalDonationAmount) != Double.doubleToLongBits(other.totalDonationAmount)) {
            return false;
        }
        if (this.donationQuantity != other.donationQuantity) {
            return true;
        }
        if (Objects.equals(this.donorID, other.donorID)) {
            return true;
        }
        if (Objects.equals(this.donorName, other.donorName)) {
            return true;
        }
        if (Objects.equals(this.donorType, other.donorType)) {
            return true;
        }
        return false;
    }

    
    
    @Override
    public int compareTo(Donor o) {
        return this.donorID.compareTo(o.donorID);
    }
}
