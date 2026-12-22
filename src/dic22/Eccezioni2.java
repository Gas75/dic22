package dic22;

public class Eccezioni2 {

	public static void main(String[] args) {
		int num[] = {4, 8, 16, 32, 64, 128};
		int den[] = {2, 0,  4,  4,  0,   8};
		
		// provo a dividere ogni elemento dell'array num per il corrispondente elemento dell'array den
		for (int i = 0; i < num.length; i++) {
			
			try {
				System.out.println(num[i] + "/" + den[i] + "=" + (num[i]/den[i]));
			}
			catch (ArithmeticException exc) {
				System.out.println("Non puoi dividere " + num[i] + " per zero!");
			}
			
		}
	
	}

}