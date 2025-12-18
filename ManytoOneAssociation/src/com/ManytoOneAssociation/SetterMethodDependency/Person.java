package com.ManytoOneAssociation.SetterMethodDependency;

public class Person {
	private String pid;
	private String pname;
	private String Pmobileno;
	private String paddress;
	
	public void setpid(String pid) {
		this.pid=pid;
	}
	public String getPid() {
		return pid;
	}
	public void setPname(String pname) {
		this.pname=pname;
	}
public String getPname() {
	return pname;
	
}
public void setPmobileno(String Pmobileno) {
	this.Pmobileno=Pmobileno;
}
public String getPmobileno() {
return Pmobileno;	
}
public void setpaddress(String paddress) {
	this.paddress=paddress;
}
public String getpaddress() {
	return paddress;
}
}
