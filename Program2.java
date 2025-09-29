import java.util.*;
class Program2 {
	public static void main(String[]args) {
		
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Row:");
	int row = sc.nextInt();
		
		int num = 64+row;
		int num2 = row;
		for(int i=1; i<=row; i++) {
			
			int n3 = num2;	
			for(int j=1; j<=row; j++) {
				System.out.print((char)num + ""+n3-- + "	");
			}
		System.out.println();
		num2++;
		}
	}
}
