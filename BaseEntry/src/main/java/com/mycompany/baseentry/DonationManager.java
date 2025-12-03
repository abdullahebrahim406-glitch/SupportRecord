/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baseentry;

/**
 *
 * @author Dr.YAHYA
 */
import java.util.ArrayList;
public class DonationManager extends BaseEntity {
    private ArrayList<Donor> donors=new ArrayList<>();
    private ArrayList<Donation> donations=new ArrayList<>();
    private Fund fund=new Fund();
    public void addDonor(Donor d){donors.add(d);}
    public void addDonation(Donation dn){donations.add(dn);fund.addDonation(dn.getAmount());}
    public void listDonations(){
        for(Donation d:donations){
            System.out.println("Donor: "+d.getDonor().getName()+" | Amount: "+d.getAmount());
        }
    }
    public double getTotalFunds(){return fund.getTotalAmount();}
}
