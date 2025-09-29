import java.util.*;
class Program9 {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter row:");
		int row = sc.nextInt();

		int ch = 64+row;
		for(int i=1; i<=row; i++) {
			
			int n2 = ch;
			for(int j=1; j<=row-i+1; j++) {

				if(i%2==0) {
					System.out.print((char)n2-- + "	");
				} else {
					System.out.print(j+ "	");
				}
			}
		System.out.println();
		ch--;
		}
	}
}
