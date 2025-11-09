package Javainterviewquestion;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the number:");
		int num=sc.nextInt();//1234
		
		//1. using algorthim
		/*int rev=0;
		while(num!=0)
		{
			rev=rev*10+num%10;
			num=num/10;
		}*/
		
		//using string buffer 
		/*StringBuffer sb=new StringBuffer(String.valueOf(num));
		StringBuffer rev=sb.reverse();
		System.out.println("Reverse Number is:"+ rev);*/
		
		//using stringbuilder class
		
		StringBuilder sb1=new StringBuilder();
		sb1.append(num);
		StringBuilder rev=sb1.reverse();
		System.out.println("Reverse Number is:"+rev);
		
		
		
		
	}

}
