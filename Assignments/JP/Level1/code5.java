import java.util.*;
class Demo{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter temp in Celsius: ");
		float c = sc.nextFloat();
		float f = (9/5)*c + 32;
		System.out.println("Temp in Fahrenheit: "+f);
	}
}
