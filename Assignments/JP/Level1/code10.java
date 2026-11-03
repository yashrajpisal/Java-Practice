


import java.util.*;
class Demo{
	void add(int n1,int n2){
		int res = n1+n2;
		System.out.println("Addition : "+res);
	}
	void sub(int n1,int n2){
		int res = n1-n2;
		System.out.println("Subtraction :"+res);
	}
	void mul(int n1,int n2){
		int res = n1*n2;
		System.out.println("Multiplication :"+res);
	}
	void div(int n1,int n2){
		int res = n1/n2;
		System.out.println("Division :"+res);
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number1 :");
		int n1 = sc.nextInt();
		System.out.print("Enter number2 :");
		int n2 = sc.nextInt();
		Demo obj = new Demo();
		obj.add(n1,n2);
		obj.sub(n1,n2);
		obj.mul(n1,n2);
		obj.div(n1,n2);
	}
}
