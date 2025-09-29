package com.codegym.local_classes;

public class Customer {
    private int id;
    private String name;

    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public boolean validateAddress(String currentAddress) {
        class Address {
            private String address;

            public Address(String address) {
                this.address = address;
            }

            public boolean validate() {
                if (this.address != "") {
                    return true;
                }
                return false;
            }
        }

        Address customerAddress = new Address(currentAddress);
        return customerAddress.validate();
    }

    @Override
    public String toString() {
        return "Customer [id=" + id + ", name=" + name + "]";
    }
}
