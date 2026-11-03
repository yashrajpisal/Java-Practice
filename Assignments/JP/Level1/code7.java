

import java.util.*;
class Demo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Num1: ");
		int a = sc.nextInt();
		System.out.print("Enter Num2: ");
		int b = sc.nextInt();
		System.out.print("Enter Num3: ");
		int c = sc.nextInt();
		if( a > b && a > c)
			System.out.println(a+" is largest number");
		else if( b>c)
			System.out.println(b+" is largest number");
		else
			System.out.println(c+" is largest number");
	}
}
