package com.ManytoOneAssociation.SetterMethodDependency;

public class Fooditem {
private String foodname;
private String foodtype;
private String foodquantity;
private String foodprice;
private Person person;
public void setfoodname(String foodname) {
	this.foodname=foodname;
	
}
public String getfoodname() {
	return foodname;
}
public void setfoodtype(String foodtype) {
	this.foodtype=foodtype;
}
public String getfoodtype() {
	return foodtype;
}
public void setfoodquantity(String foodquantity) {
	this.foodquantity=foodquantity;
}
public String getfoodquantity() {
	return foodquantity;
}
public void setfoodprice(String foodprice) {
	this.foodprice=foodprice;
}
public String getfoodprice() {
	return foodprice;
}
public void setperson(Person person) {
	this.person=person;
}
public Person getperson() {
return person;
}

public void getfooditemdetails() {
	System.out.println("Food Item Details");
	System.out.println("----------------------");
	System.out.println("foodname : "+foodname);
	System.out.println("foodtype : "+foodtype);
	System.out.println("foodquantity : "+foodquantity);
	System.out.println("foodprice : "+foodprice);
	System.out.println();
	System.out.println("person details");
	System.out.println("------------------------");
	System.out.println("person id : "+person.getPid());
	System.out.println("person name : "+person.getPname());
	System.out.println("person mobile number : "+person.getPmobileno());
	System.out.println("person Address : "+person.getpaddress());
	System.out.println("====================");
}

}