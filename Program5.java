import java.util.*;
class Program5 {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();

		int num = 1;
		for(int i=1; i<=row; i++) {
			
			int n2 = num;
			for(int j=1; j<=i; j++) {
				System.out.print(n2*j+ "	");
			}
		System.out.println();
		num++;
		}
	}
}
