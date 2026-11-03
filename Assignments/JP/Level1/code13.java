
import java.util.*;
class Demo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number: ");
		int n = sc.nextInt();
		int sum = n*(n+1)/2;
		System.out.println("The sum of "+n+" number is: "+ sum);
	}
}
