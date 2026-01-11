package com.springbootacademy.pos.entity;

import com.vladmihalcea.hibernate.type.json.JsonType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import org.hibernate.annotations.Type;
import org.hibernate.annotations.TypeDef;
import org.hibernate.annotations.TypeDefs;

import java.util.ArrayList;

@Entity
@Table(name = "customer")
@TypeDefs({
        @TypeDef(name="json",typeClass= JsonType.class)
})
public class Customer {

    @Id
    @Column (name = "customer_id",length = 45)
    private int customerId;

    @Column (name = "customer_name",length = 100,nullable = false)
    private String customerName;

    @Column (name = "customer_address",length = 255)
    private String customerAddress;

    @Column (name = "customer_salary",length = 255)
    private double customerSalary;


    @Type(type ="json")
    @Column (name = "contact_numbers",length = 255)
    private ArrayList customerNumber;

    @Column (name = "nic")
    private String nic;

    @Column (name = "active_status"  , columnDefinition = "TINYINT default 1")
    private boolean active;


    public Customer() {
    }


    public Customer(int customerId, String customerName, String customerAddress, double customerSalary, ArrayList customerNumber, String nic, boolean active) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerAddress = customerAddress;
        this.customerSalary = customerSalary;
        this.customerNumber = customerNumber;
        this.nic = nic;
        this.active = active;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public double getCustomerSalary() {
        return customerSalary;
    }

    public void setCustomerSalary(double customerSalary) {
        this.customerSalary = customerSalary;
    }

    public ArrayList getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(ArrayList customerNumber) {
        this.customerNumber = customerNumber;
    }

    public String getNic() {
        return nic;
    }

    public void setNic(String nic) {
        this.nic = nic;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId=" + customerId +
                ", customerName='" + customerName + '\'' +
                ", customerAddress='" + customerAddress + '\'' +
                ", customerSalary=" + customerSalary +
                ", customerNumber=" + customerNumber +
                ", nic='" + nic + '\'' +
                ", active=" + active +
                '}';
    }
}
