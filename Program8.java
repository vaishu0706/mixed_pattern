import java.util.*;
class Program8 {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();
	
		int num = (row*row+row)/2;
		int n2 = 64+num;
		for(int i=1; i<=row; i++) {
			
			for(int j=1; j<=row-i+1; j++) {
				System.out.print((char)n2 + "	");
				n2--;
			}
		System.out.println();
		}

	
	}
}
