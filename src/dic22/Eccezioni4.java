package dic22;

public class Eccezioni4 {

	public static void main(String[] args) {
		int num[] = {4, 8, 16, 32, 64, 128, 256, 512};
		int den[] = {2, 0,  4,  4,  0,   8};

		// versione alternativa di Eccezioni3, con un unico try
		for (int i = 0; i < num.length; i++) {
			
			try { // tutte le eccezioni saranno scatenate qui dentro
				System.out.println(num[i] + "/" + den[i] + "=" + (num[i]/den[i]));
			}
			catch (ArithmeticException exc) {
				System.out.println("Non puoi dividere " + num[i] + " per zero!");
			}
			catch (ArrayIndexOutOfBoundsException exc) {
				System.out.println("Denominatore inesistente, programma terminato");
			}
			/*catch (Exception e) {
				System.out.println("Qualcosa non ha funzionato, contattare lo sviluppatore");
			}*/
			
		}
		
	}

}
