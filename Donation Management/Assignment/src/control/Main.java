/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;
import adt.SortedArrayList;
import control.DistributionControl;
import boundary.DistributionMaintenanceUI;
import dao.*;
import entity.*;
import java.awt.dnd.DnDConstants;
import adt.ListInterface;

/**
 *
 * @author User
 */
public class Main {
    DistributionControl distributionControl = new DistributionControl();
    
    public static ListInterface<Distribution> distributions = new SortedArrayList<>();
    public static ListInterface<Donee> donee = new SortedArrayList<>();
    public static ListInterface<Donee> request = new SortedArrayList<>();
    public static ListInterface<DonationItem> itemList = new SortedArrayList<>();
    public static ListInterface<Donation> DonationList = new SortedArrayList<>();
    public static ListInterface<Donor> donorList = new SortedArrayList<>();
    
    public static DonationItemInitializer donationItemInitializer = new DonationItemInitializer();
    public static DistributionInitializer distributionInitializer = new DistributionInitializer();
    public static DoneeInitialize doneeInitializer = new DoneeInitialize();
    public static DonorInitializer donerInitializer = new DonorInitializer();
    public static DonationInitializer donationInitializer = new DonationInitializer();
    public static RequestListInitialize requestListInitialize = new RequestListInitialize();
    
    
    public static void main(String[] args) {
       DoneeInitialize doneeInit = new DoneeInitialize();
       DonationItemInitializer donationItemInit= new DonationItemInitializer();
       DistributionInitializer distributionInit = new DistributionInitializer();
       DonorInitializer donorInit = new DonorInitializer();
       DonationInitializer donationInit = new DonationInitializer();
       RequestListInitialize requestInit = new RequestListInitialize();
       
       control.Main.donee = doneeInit.DoneeInitialize();
       control.Main.itemList = donationItemInit.DonationItemInitializer();
       control.Main.distributions = distributionInit.initializeDistributions();
       control.Main.donorList = donorInit.intitializeDonor();
       control.Main.DonationList = donationInit.DonationInitialize();
       control.Main.request = requestInit.RequestListInitialize();
       
        control.DistributionControl.main(args);
        
     }
}