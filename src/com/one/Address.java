package com.one;

public class Address {
    private String houseNumber;
    private String street;
    private String city;
    private String pincode;

    public Address(String houseNumber, String street, String city, String pincode) {
        this.houseNumber = houseNumber;
        this.street = street;
        this.city = city;
        this.pincode = pincode;
    }
public void displayAddress(){
        System.out.println(houseNumber +" "+street+" "+city+" "+pincode);
}


}
