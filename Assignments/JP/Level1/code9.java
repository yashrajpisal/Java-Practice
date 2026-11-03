


import java.util.*;
class Demo{
	void sq(int n){
		int res = n*n;
		System.out.println("Square of "+n+" is "+ res);
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number: ");
		int a = sc.nextInt();

		Demo obj = new Demo();
		obj.sq(a);
	}
}
