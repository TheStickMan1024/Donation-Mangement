/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author User
 */
import adt.SortedArrayList;
import entity.Donation;
import entity.DonationItem;
import entity.Donor;
import java.util.Calendar;
import java.util.Date;
import adt.ListInterface;

public class DonationInitializer {

    public ListInterface<Donation> DonationInitialize() {
        ListInterface<Donation> dList = new SortedArrayList<>();
        ListInterface<DonationItem> DonationItem = control.Main.itemList;
        ListInterface<Donor> donor = control.Main.donorList;

        Date todayDate = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(todayDate);
        calendar.add(Calendar.WEEK_OF_YEAR, -1);
        Date lastWeekDate = calendar.getTime();

        calendar.setTime(todayDate);
        calendar.add(Calendar.MONTH, -1);
        Date lastMonthDate = calendar.getTime();

        dList.add(new Donation("DNT0001", 5000, DonationItem, donor.getEntry(1), todayDate));
        dList.add(new Donation("DNT0002", 500, DonationItem, donor.getEntry(2), lastWeekDate));
        dList.add(new Donation("DNT0003", 2500, DonationItem, donor.getEntry(3), lastMonthDate));
        dList.add(new Donation("DNT0004", 600, DonationItem, donor.getEntry(4), todayDate));
        dList.add(new Donation("DNT0005", 700, DonationItem, donor.getEntry(5), lastWeekDate));
        dList.add(new Donation("DNT0006", 1500, DonationItem, donor.getEntry(6), lastMonthDate));
        dList.add(new Donation("DNT0007", 1000, DonationItem, donor.getEntry(7), todayDate));
        dList.add(new Donation("DNT0008", 3000, DonationItem, donor.getEntry(8), lastWeekDate));
        dList.add(new Donation("DNT0009", 600, DonationItem, donor.getEntry(9), lastMonthDate));
        dList.add(new Donation("DNT0010", 500, DonationItem, donor.getEntry(10), todayDate));
        dList.add(new Donation("DNT0011", 350, DonationItem, donor.getEntry(11), lastWeekDate));
        dList.add(new Donation("DNT0012", 900, DonationItem, donor.getEntry(12), lastMonthDate));
        dList.add(new Donation("DNT0013", 750, DonationItem, donor.getEntry(13), todayDate));
        dList.add(new Donation("DNT0014", 960, DonationItem, donor.getEntry(14), lastWeekDate));
        dList.add(new Donation("DNT0015", 780, DonationItem, donor.getEntry(15), lastMonthDate));
        dList.add(new Donation("DNT0016", 1050, DonationItem, donor.getEntry(16), todayDate));
        dList.add(new Donation("DNT0017", 1100, DonationItem, donor.getEntry(17), lastWeekDate));
        dList.add(new Donation("DNT0018", 1200, DonationItem, donor.getEntry(18), lastMonthDate));
        dList.add(new Donation("DNT0019", 1350, DonationItem, donor.getEntry(19), todayDate));
        dList.add(new Donation("DNT0020", 800, DonationItem, donor.getEntry(20), lastWeekDate));
        dList.add(new Donation("DNT0021", 1000, DonationItem, donor.getEntry(21), lastMonthDate));
        dList.add(new Donation("DNT0022", 1200, DonationItem, donor.getEntry(22), todayDate));
        dList.add(new Donation("DNT0023", 1400, DonationItem, donor.getEntry(23), lastWeekDate));
        dList.add(new Donation("DNT0024", 1600, DonationItem, donor.getEntry(24), lastMonthDate));
        return dList;
    }
}
