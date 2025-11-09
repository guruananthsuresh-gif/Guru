package Day2;

public class DataType {

	public static void main(String[] args) {
		// numeric data types
		int a=100 , b=200;
		System.out.println("The value of a is:"+a);
		System.out.println("The value of b is:"+b);
		System.out.println(a+b);
		System.out.println("The sum of a and b is:"+(a+b));
		
		byte by=125;
		System.out.println(by);
		
		short sh=3535;
		System.out.println(sh);
		
		long l=212131132132L;
		System.out.println(l);
		
		//Decimal numbers - Float , Double
		
		float item_price=15.5f;
		System.out.println(item_price);
		
		double dbl=1234.4343412;
		System.out.println(dbl);
		
		char grade='A';
		System.out.println(grade);
		
		String name="guru";
		System.out.println(name);
		
		//char ch='abc'; invalid should contain single character
		//String ch='abc;' invalid should contain ""
		//String ch='a'; invaalid contain ''
		//String ch="A"; // valid contains ""
		
		boolean b1=true; // allows only true or false
		System.out.println(b1);
		
		//boolean bl="true"; invalid contains "" as string
		
		
	}

}
