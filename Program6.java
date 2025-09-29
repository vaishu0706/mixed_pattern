import java.util.*;
class Program6 {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();

		for(int i=1; i<=row; i++) {
			
			int ch = 96+row;
			int num = row;
			for(int j=1; j<=i; j++) {

				if(i%2==0) {
					System.out.print(num-- + "	");
				} else {
					System.out.print((char)ch-- + "	");
				}
			}
		System.out.println();
		}
	}
}
