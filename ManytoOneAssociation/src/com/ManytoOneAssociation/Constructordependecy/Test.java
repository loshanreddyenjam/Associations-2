package com.ManytoOneAssociation.Constructordependecy;

public class Test {

	public static void main(String[] args) {
		Customer customer=new Customer("c111","prabhas","9898989898","hyderabad"); 
		Orders order1=new Orders("i111","samsung mobile","90000",customer);
		Orders order2=new Orders("i112","realme mobile","70000",customer);
		Orders order3=new Orders("i113","poco mobile","80000",customer);
		order1.getOrderDetails();
		order2.getOrderDetails();

		order3.getOrderDetails();




	}

}
