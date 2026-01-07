/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import adt.SortedArrayList;
import java.util.Objects;
import adt.ListInterface;

/**
 *
 * @author 60116
 */
public class Donee implements Comparable<Donee> {

     private String id;
    private String name;
    private String category;
    private String email;
    private String phoneNo;
    
    private Donation requestList = new Donation();


    public Donee() {
    }

    public Donee(String id, String name, String category, String email, String phoneNo) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.email = email;
        this.phoneNo = phoneNo;
    }


    
    public Donee(String id, String name, String category, String email, String phoneNo, Donation requestList ) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.email = email;
        this.phoneNo = phoneNo;
        this.requestList = requestList;
    }
    

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public Donation getRequestList() {
        return requestList;
    }

    public void setRequestList(Donation requestList) {
        this.requestList = requestList;
    }

    @Override
    public String toString() {
        return "Donee{" + "id=" + id + ", name=" + name + ", category=" + category + ", email=" + email + ", phoneNo=" + phoneNo + ", requestList=" + requestList + '}';
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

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
        final Donee other = (Donee) obj;

        if (Objects.equals(this.id, other.id)) {
            return true;
        }
        if (Objects.equals(this.phoneNo, other.phoneNo)) {
            return true;
        }
        if (Objects.equals(this.email, other.email)) {
            return true;
        }
        if (Objects.equals(this.name, other.name)) {
            return true;
        }
        return false;
    }

    @Override
    public int compareTo(Donee d) {
        if (this.id.compareTo(d.id) > 0) {
            return 1;
        } else if (this.id.equals(d.id) || this.phoneNo.equals(d.phoneNo) || this.email.equals(d.email)) {
            return 0;
        } else {
            return -1;
        }
    }
}
