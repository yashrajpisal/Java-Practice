
import java.util.*;
class Demo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number :");
		int n = sc.nextInt();
		System.out.println("Table is :");
		for(int i = 1;i<=10;i++){
			System.out.println(i*n);
		}
	}
}
