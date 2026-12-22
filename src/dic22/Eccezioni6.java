// Scrivere un programma che tenta di calcolare la radice quadrata di un rapporto, con il dovuto controllo delle eccezioni
package dic22;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Eccezioni6 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		try {
			System.out.print("Immetti il numeratore: ");
			int num = input.nextInt();
			System.out.print("Immetti il denominatore: ");
			int den = input.nextInt();
			System.out.println("Calcolo in corso...");
			Thread.sleep(2000); // esecuzione del programma sospesa per 2 secondi
			
			try { // per gestire le eventuali eccezioni del worker div()
				System.out.println(DivisioneRadice.div(num, den));
			}
			catch (Exception e) {
				System.out.println(e.getMessage()); // getMessage() stampa l'argomento dei costruttori di Exception
			}
			
		}
		catch (InputMismatchException ime) {
			System.out.println("Dato immesso incompatibile");
		}
		catch (Exception exc) {
			System.out.println("Problema imprevisto, contattare lo sviluppatore");
		}
		finally {
			input.close();
			System.exit(0);
		}
		
	}

}