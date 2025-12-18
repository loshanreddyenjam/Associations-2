package com.ManytoOneAssociation.Constructordependecy;

public class Orders {
	private String itemid;
	private String itemname;
	private String itemprice;
	private Customer customer;
	public Orders(String itemid, String itemname, String itemprice, Customer customer) {
	
		this.itemid = itemid;
		this.itemname = itemname;
		this.itemprice = itemprice;
		this.customer = customer;
	}
	
 public void getOrderDetails() {
	 System.out.println("Order details");
	 System.out.println("-----------------------");
	 System.out.println("item id : "+itemid);
	 System.out.println("item name : "+itemname);
	 System.out.println("itemprice :" +itemprice);
	 System.out.println();
	 
	 System.out.println("customer id : "+customer.getCid());
	 System.out.println("customer name : "+customer.getCname());
	 System.out.println("customer mobile number : "+customer.getCmobile());
	 System.out.println("customer address : "+customer.getCaddress());
	 System.out.println("===========================");

 }
	
	

}
