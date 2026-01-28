package com.cjc.bms.client;
import com.cjc.bms.cjc.service.*;
import com.cjc.bms.serviceimpl.*;
import java.util.Scanner;

public class Test {
	
	
	public static void main(String args[])
	{
		Rbi bank=new SBI();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter account no");
		int accountno=sc.nextInt();
		System.out.println("Enter address");
		String addrss=sc.next();
		System.out.println("Enter adharno");
		long adharno=sc.nextLong();
		System.out.println("Enter age");
		byte age=sc.nextByte();
		System.out.println("Enter balance");
		double balance=sc.nextDouble();
		System.out.println("Enter emailid");
		String emailid=sc.next();
		System.out.println("Enter mobileno");
		long mobileno=sc.nextLong();
		System.out.println("Enter name");
		String name=sc.next();
		System.out.println("Enter panid");
		String panid=sc.next();
		
	}
}
