package Javainterviewquestion;

import java.util.Scanner;

public class PalingromeString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter you string:");
		String Str=sc.next();
		String org_str=Str;
		String rev="";
		int len= Str.length();
		for(int i=len-1;i>=0;i--)
		{
			rev=rev+Str.charAt(i);
		}
		if(org_str.equals(rev))
		{
			System.out.println(org_str+" is palindrome String");
		}
			else
			{
				System.out.println(org_str+" is not palindrome String");
			}
		
		

	}

}
