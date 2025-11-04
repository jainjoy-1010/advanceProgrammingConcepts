package com.example.advanceprogrammingconcepts.constructors;

public class Address {
    String houseNumber;
    String pinCode;
    String area;

    Address (String houseNumber, String pinCode, String area){
        this.houseNumber = houseNumber;
        this.pinCode = pinCode;
        this.area = area;
    }

    Address(Address address){
        this.houseNumber = address.houseNumber;
        this.pinCode = address.pinCode;
        this.area = address.area;
    }

}
