package Day2;

public class VariavlesDemo {

	public static void main(String[] args) {
		//int a; //declaration
		//a=100; //assignment
		//int a=100; duplicate variable
		/*int a=100; //single statement(decleration+assignment)
		a=200;// to change the value
		System.out.println(a);
		//System.out.println("a");// it will consider as string*/
		
		/*approach 1 // if all data type are in different data type
		int a=100;
		int b=200;
		int c=300;*/
		
		/*approach 2 // if all data type are in same data type
		int a,b,c;
		a=100;
		b=200;
		c=300;*/
		
		//approach 3 // if all data type are in same data type
		int a=100, b=200 , c=300;
		System.out.println("the value of a is:"+a);
		System.out.println(b);  
		System.out.println(c); 
		System.out.println(a+b+c);// it consider as addition
		System.out.println(a+" "+b+" "+c);// consider as string and seperate value
	}

}
