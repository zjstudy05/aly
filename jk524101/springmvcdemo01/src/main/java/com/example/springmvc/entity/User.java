package com.example.springmvc.entity;




public class User {
    private  String uname;
    private  String upwd;
    private  int uage;
//
//
    public String getUname() {
        return uname;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    public String getUpwd() {
        return upwd;
    }

    public void setUpwd(String upwd) {
        this.upwd = upwd;
    }

    public int getUage() {
        return uage;
    }

    public void setUage(int uage) {
        this.uage = uage;
    }

    @Override
    public String toString() {
        return "User{" +
                "uname='" + uname + '\'' +
                ", upwd='" + upwd + '\'' +
                ", uage=" + uage +
                '}';
    }
    //增加地址字段属性
//        private  Address address;
//    public Address getAddress() {
//        return address;
//    }
//    public void setAddress(Address address) {
//        this.address = address;
//    }
//
//    @Override
//    public String toString() {
//        return "User{" +
//                "uname='" + uname + '\'' +
//                ", upwd='" + upwd + '\'' +
//                ", uage=" + uage +
//                ", address=" + address +
//                '}';
//    }
}
