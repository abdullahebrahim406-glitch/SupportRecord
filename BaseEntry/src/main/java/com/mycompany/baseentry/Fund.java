/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baseentry;

/**
 *
 * @author Dr.YAHYA
 */
public class Fund extends BaseEntity {
    private double totalAmount=0;
    public void addDonation(double amount){totalAmount+=amount;}
    public double getTotalAmount(){return totalAmount;}
}
