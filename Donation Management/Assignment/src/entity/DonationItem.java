/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author leech
 */
public class DonationItem implements Serializable, Comparable<DonationItem> {

    private String itemID;
    private String itemName; 
    private String category;
    private int quantity;

    public DonationItem(String itemID, String itemName, String category, int quantity) {
        this.itemID = itemID;
        this.itemName = itemName;
        this.category = category;
        this.quantity = quantity;
    }

    public String getItemID() {
        return itemID;
    }

    public String getItemName() {
        return itemName;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setItemID(String itemID) {
        this.itemID = itemID;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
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
        final DonationItem other = (DonationItem) obj;
        
        if (Objects.equals(this.itemID, other.itemID)) {
            return true;
        }
        return Objects.equals(this.itemName, other.itemName);
    }

    
    
    @Override
    public int compareTo(DonationItem o) {
        if (this.itemID.compareTo(o.itemID) > 0){
            return 1;
        }else if(this.itemID.equals(o.itemID) || this.itemName.equals(o.itemName)){
            return 0;
        }else{
            return -1;
        }
    }

    @Override
    public String toString() {
        return "DonationItem{" + "itemID=" + itemID + ", itemName=" + itemName + ", category=" + category + ", quantity=" + quantity + '}';
    }

}
