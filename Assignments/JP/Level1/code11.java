

import java.util.*;
class Demo{
	void Carea(float r){
		float area = (22/7)*r*r;
		System.out.println("Area of circle : "+area);
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter radius of circle: ");
		float r = sc.nextFloat();
		Demo obj = new Demo();
		obj.Carea(r);
	}
}
