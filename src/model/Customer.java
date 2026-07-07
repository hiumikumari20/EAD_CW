/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Nitro 5
 */
public class Customer {
    private String customId;
    private String customName;
    private String contactNo;
    
    //default constructor
    public Customer(){}
    
    public Customer(String customId, String customName, String contactNo){
       this.customId = customId;
       this.customName = customName;
       this. contactNo = contactNo;
    }

    public String getCustomId() {
        return customId;
    }

    public String getCustomName() {
        return customName;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setCustomId(String customId) {
        this.customId = customId;
    }

    public void setCustomName(String customName) {
        this.customName = customName;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }
    
   
}
