/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baseentry;

/**
 *
 * @author Dr.YAHYA
 */
import java.util.Scanner;
public class UI extends BaseEntity {
    private DonationManager manager=new DonationManager();
    private Scanner input=new Scanner(System.in);
    public void start(){
        while(true){
            System.out.println("\n1. Add Donor");
            System.out.println("2. Add Donation");
            System.out.println("3. List Donations");
            System.out.println("4. Total Funds");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int c=input.nextInt(); input.nextLine();
            switch(c){
                case 1: addDonorUI(); break;
                case 2: addDonationUI(); break;
                case 3: manager.listDonations(); break;
                case 4: System.out.println("Total: "+manager.getTotalFunds()); break;
                case 5: return;
            }
        }
    }
    private void addDonorUI(){
        System.out.print("Enter donor name: ");
        String name=input.nextLine();
        System.out.print("Enter donor phone: ");
        String phone=input.nextLine();
        if(!Validator.isValidName(name)){System.out.println("Invalid name!");return;}
        manager.addDonor(new Donor(name,phone));
        System.out.println("Donor added!");
    }
    private void addDonationUI(){
        System.out.print("Enter donor name: ");
        String name=input.nextLine();
        System.out.print("Enter donation amount: ");
        double amount=input.nextDouble(); input.nextLine();
        if(!Validator.isValidAmount(amount)){System.out.println("Invalid amount!");return;}
        Donor donor=new Donor(name,"");
        Donation dn=new Donation(donor,amount);
        manager.addDonation(dn);
        System.out.println("Donation added!");
    }
}
