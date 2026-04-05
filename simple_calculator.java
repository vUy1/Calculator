import java.util.*;

public class Progam {
	public static void Calculator(String input) {
		if(input.isEmpty() || input.equals("0")) {
			System.out.println(0);
			
		} else if (input.contains("+")) {
			int idx = input.indexOf("+");
			double sum = 0;
			int n = Integer.parseInt(input.substring(0, idx));
			int n2 = Integer.parseInt(input.substring(idx+1, input.length()));
			sum = n + n2;
			System.out.println(sum);
			
		} else if(input.contains("-")) {
			int idx = input.indexOf("-");
			double diff = 0;
			int n = Integer.parseInt(input.substring(0, idx));
			int n2 = Integer.parseInt(input.substring(idx+1, input.length()));
			diff = n - n2;
			System.out.println(diff);
			
		} else if(input.contains("*")) {
			int idx = input.indexOf("*");
			double prod = 0;
			int n = Integer.parseInt(input.substring(0, idx));
			int n2 = Integer.parseInt(input.substring(idx+1, input.length()));
			prod = n * n2;
			System.out.println(prod);
			
		} else{
			int idx = input.indexOf("/");
			double div = 0;
			int n = Integer.parseInt(input.substring(0, idx));
			int n2 = Integer.parseInt(input.substring(idx+1, input.length()));
			if(n2==0) {
				System.out.println("Error");
			} else {
				div = (double) n/n2; 
				System.out.println(div);
			}
		}
	}
	
	public static void main(String args[]) {
		Scanner in = new Scanner(System.in);
		String input = in.nextLine();
		Calculator(input);
		in.close();
	}
}
