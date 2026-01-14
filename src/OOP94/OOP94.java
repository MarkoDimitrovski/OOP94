package OOP94;

public class OOP94 {
	public static int Min(int n1, int n2, int n3) {
		int min=0;
		if (n1<n2 && n1<n3) {
			min=n1;
		}
		else if(n2<n3) {
			min=n2;
		}
		else {
			min=n3;
		}
		return min;
	}
	
	 
	public static void main(String[] args) {
		System.out.println("Minimumot e: "+Min(2,3,7));
	}
}
