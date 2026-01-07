package entity;


import java.io.Serializable;
import java.util.Date;
import java.util.Objects;
import adt.ListInterface;

/**
 *
 * @author Kat Tan
 */
public class Donation implements Serializable, Comparable<Donation> {

 private String donationID;

    private double cash;
    private ListInterface<DonationItem> donateItem;
    private Donor donor;
    private Date donationDate;

    public Donation() {
    }

    public Donation(String donationID, double cash, ListInterface<DonationItem> donateItem, Donor donor, Date donationDate) {
        this.donationID = donationID;
        this.cash = cash;
        this.donateItem = donateItem;
        this.donor = donor;
        this.donationDate = donationDate;
    }
    
    public Donation(ListInterface<DonationItem> donateItem, double cash) {
        this.cash = cash;
        this.donateItem = donateItem;
    }

    public String getDonationID() {
        return donationID;
    }

    public void setDonationID(String donationID) {
        this.donationID = donationID;
    }

    public double getCash() {
        return cash;
    }

    public void setCash(double cash) {
        this.cash = cash;
    }

    public ListInterface<DonationItem> getDonateItem() {
        return donateItem;
    }

    public void setDonateItem(ListInterface<DonationItem> donateItem) {
        this.donateItem = donateItem;
    }

    public Donor getDonor() {
        return donor;
    }

    public void setDonor(Donor donor) {
        this.donor = donor;
    }

    public Date getDonationDate() {
        return donationDate;
    }

    public void setDonationDate(Date donationDate) {
        this.donationDate = donationDate;
    }

    @Override
    public int compareTo(Donation o) {
        return this.donationID.compareTo(o.donationID);
    }

    @Override
    public int hashCode() {
        int hash = 5;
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
        final Donation other = (Donation) obj;
      
        if (Objects.equals(this.donationID, other.donationID)) {
            return true;
        }
        if (Objects.equals(this.donateItem, other.donateItem)) {
            return true;
        }
        return false;
    }
    
    

    @Override
    public String toString() {
        return "Donation{" + "donationID=" + donationID + ", cash=" + cash + ", donateItem=" + donateItem + ", donor=" + donor + ", donationDate=" + donationDate + '}';
    }
    
}
