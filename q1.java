package anbupackage;


public class q1{
	public static void main(String[] args) {
		int[] a= {1,10};
		int x=0;
		for (int i=1;i<=a.length;i++) {
			if(i!=a[i-1]) {
				System.out.println("The missing number is "+i);
				i++;
			}
			x++;

		}
		
		if(x==a.length-1) {
			System.out.println("No missing numbers");
		}
		
	}
}