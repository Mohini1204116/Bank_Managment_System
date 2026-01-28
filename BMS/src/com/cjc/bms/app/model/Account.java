package com.cjc.bms.app.model;

public class Account {
	
	private long accountno;
	private String name;
	private long adharno;
	private String panid;
	private long mobileno;
	private byte age;
	private String address;
	private double balance;
	private String emailid;
	public void setAccountno(long accountno)
	{
		
		this.accountno=accountno;
	}
	public void setName(String name)
	{
		
		this.name=name;
	}
	public void setAdharno(long adharno)
	{
		
		this.adharno=adharno;
	}
	public void setPanid(String panid)
	{
		
		this.panid=panid;
		
	}
	public void setMobileno(long mobileno)
	{
		
		this.mobileno=mobileno;
	}
	public void setAge(byte age)
	{
		
		this.age=age;
	}
	public void setAddress(String address)
	{
		
		this.address=address;
	}
	public void setBalance(double balance)
	{
		
		this.balance=balance;
	}
	public void setEmailid(String emailid)
	{
		
		this.emailid=emailid;
	}
	
	public long getAccountno(long accountno)
	{
		
		 return accountno;
	}
	public String getName(String name)
	{
		
		return name;
	}
	public long getAdharno(long adharno)
	{
		
		return adharno;
	}
	public String getPanid(String panid)
	{
		
		return panid;
		
	}
	public long getMobileno(long mobileno)
	{
		
		return mobileno;
	}
	public byte getAge(byte age)
	{
		
		return age;
	}
	public String getAddress(String address)
	{
		
		return address;
	}
	public double getBalance(double balance)
	{
		
		return balance;
	}
	public String getEmailid(String emailid)
	{
		
		return emailid;
	}
	
}
