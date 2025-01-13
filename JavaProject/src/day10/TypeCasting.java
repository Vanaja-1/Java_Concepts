package day10;

public class TypeCasting {

	public static void main(String[] args) {
		
		//1. Widening (Automatic) Type casting: (lower -> higher)
		
		// byte->short->int->long->float->double
		
		byte b=100;
		short s=b;
		int i=s;
		long l=i;
		float f=l;
		double d=f;
		
		System.out.println(b); //100
		System.out.println(s); //100
		System.out.println(i); //100
		System.out.println(l); //100
		System.out.println(f); //100.0
		System.out.println(d); //100.0

		System.out.println("-----------------"); 
		
		
		
		//2. Narrowing (explicit) type casting: (higher -> lower)
		
		//double->float->long->int->short->byte`
		
		double D= 9.123456789;
		float F=(float) D;
		long L=(long) F;
		int I=(int) L;
		short S=(short)I;
		byte B= (byte)S;
		
		System.out.println(D); //9.123456789
		System.out.println(F); //9.123457
		System.out.println(L); //9
		System.out.println(I); //9
		System.out.println(S); //9
		System.out.println(B); //9


	}
	

}
