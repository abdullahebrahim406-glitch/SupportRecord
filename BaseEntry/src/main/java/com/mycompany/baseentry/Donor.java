/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baseentry;

/**
 *
 * @author Dr.YAHYA
 */
public class Donor extends BaseEntity {
    private String name;
    private String phone;
    public Donor(String name, String phone){this.name=name;this.phone=phone;}
    public String getName(){return name;}
    public String getPhone(){return phone;}
}