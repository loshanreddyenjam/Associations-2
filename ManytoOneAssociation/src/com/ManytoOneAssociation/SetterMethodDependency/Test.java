package com.ManytoOneAssociation.SetterMethodDependency;

public class Test {

	public static void main(String[] args) {
		Person person=new Person();
		person.setpid("p111");
        person.setPname("karthik");
        person.setPmobileno("9090909090");
        person.setpaddress("pinnadari");
        System.out.println();
        
        Fooditem ftm1=new Fooditem();
        ftm1.setfoodname("Chicken biryni");
        ftm1.setfoodtype("non-veg");
        ftm1.setfoodquantity("full plate");
        ftm1.setfoodprice("250");
        ftm1.setperson(person);
        
        Fooditem ftm2=new Fooditem();
        ftm2.setfoodname("mustroom chilli");
        ftm2.setfoodtype("veg");
        ftm2.setfoodquantity("full plate");
        ftm2.setfoodprice("100");
        ftm2.setperson(person);
        
        Fooditem ftm3=new Fooditem();
        ftm3.setfoodname("Sting jucice");
        ftm3.setfoodtype("cooldrinks");
        ftm3.setfoodquantity("250ml");
        ftm3.setfoodprice("20");
        ftm3.setperson(person);
        
        ftm1.getfooditemdetails();
        ftm2.getfooditemdetails();
        ftm3.getfooditemdetails();
        
	}

}
