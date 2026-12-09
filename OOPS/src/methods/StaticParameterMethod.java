package methods;
import java.util.Scanner;

public class StaticParameterMethod {
	public static void sam2(String num,String num1) {
		System.out.println("The concatinated strings are : "+num.concat(num1));
	}
	public static void main(String[] args) {
		System.out.println("Example for Static Parameter Method");
		Scanner obj=new Scanner(System.in);
		String a=obj.nextLine();
		String b=obj.nextLine();
		StaticParameterMethod.sam2(a,b);
	}

}
