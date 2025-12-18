package com.ManytoOneAssociation.Constructordependecy;

public class Customer {
private String cid;
private String cname;
private String cmobile;
private String caddress;
public Customer(String cid, String cname, String cmobile, String caddress) {
	
	this.cid = cid;
	this.cname = cname;
	this.cmobile = cmobile;
	this.caddress = caddress;
}
public String getCid() {
	return cid;
}
public String getCname() {
	return cname;
}
public String getCmobile() {
	return cmobile;
}
public String getCaddress() {
	return caddress;
}


}
