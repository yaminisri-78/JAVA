import java.util.Scanner;
public class K {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i=0;i<=n-1;i++) {
			for(int j=0;j<=n-1;j++) {
				if(j==0 || i+j==((n-1)/2) || i-j==((n-1)/2)) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			
			for(int j=0;j<n;j++) {
				if(i==0 || i==(n-1) || j==((n-1)/2)){
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.print("  ");
			
			for(int j=0;j<n;j++) {
				if(j==0 || i==0 || (j==(n-1) && i<=((n-1)/2)) || i==((n-1)/2) || (i==j && i>=((n-1)/2))){
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.print("  ");
			
			for(int j=0;j<n;j++) {
				if(j==0 && i>=((n-1)/2) || i+j==((n-1)/2) || i==((n-1)/2) || j-i==((n-1)/2) || (j==(n-1) && i>=((n-1)/2))){
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.print("  ");
			
			for(int j=0;j<n;j++) {
				if(j==0 || i==j || j==(n-1)){
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.print("  ");
			
			for(int j=0;j<=n-1;j++) {
				if(j==0 || i+j==((n-1)/2) || i-j==((n-1)/2)) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			
			for(int j=0;j<=n-1;j++) {
				if(j==0 || i==(n-1) || j==(n-1)) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.print("  ");
			
			for(int j=0;j<n;j++) {
				if(j==0 || i==0 || j==((n-1)/2) || j==(n-1)){
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.print("  ");
			
			for(int j=0;j<n;j++) {
				if(j==0 && i>=((n-1)/2) || i+j==((n-1)/2) || i==((n-1)/2) || j-i==((n-1)/2) || (j==(n-1) && i>=((n-1)/2))){
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.print("  ");
			
			for(int j=0;j<n;j++) {
				if(j==0 || i==0 || (j==(n-1) && i<=((n-1)/2)) || i==((n-1)/2) || (i==j && i>=((n-1)/2))){
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.print("  ");
			
			System.out.println( );
		}
		sc.close();
	}

}
