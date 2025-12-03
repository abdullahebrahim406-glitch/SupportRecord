/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baseentry;

/**
 *
 * @author Dr.YAHYA
 */
public class Donation extends BaseEntity {
    private Donor donor;
    private double amount;
    public Donation(Donor donor,double amount){this.donor=donor;this.amount=amount;}
    public Donor getDonor(){return donor;}
    public double getAmount(){return amount;}
}