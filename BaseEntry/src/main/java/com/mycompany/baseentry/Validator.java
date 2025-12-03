/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.baseentry;

/**
 *
 * @author Dr.YAHYA
 */
public class Validator extends BaseEntity {
    public static boolean isValidName(String name){return name!=null && name.length()>=2;}
    public static boolean isValidAmount(double amount){return amount>0;}
}
