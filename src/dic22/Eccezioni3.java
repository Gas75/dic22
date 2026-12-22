package dic22;

public class Eccezioni3 {

	public static void main(String[] args) {
		int num[] = {4, 8, 16, 32, 64, 128, 256, 512};
		int den[] = {2, 0,  4,  4,  0,   8};
		
		// provo a dividere ogni elemento dell'array num per il corrispondente elemento dell'array den
		try { // catturo l'eccezione di fine array
			
			for (int i = 0; i < num.length; i++) {
				
				try { // catturo prima l'eccezione aritmetica (divisione per zero)
					System.out.println(num[i] + "/" + den[i] + "=" + (num[i]/den[i]));
				}
				catch (ArithmeticException exc) {
					System.out.println("Non puoi dividere " + num[i] + " per zero!");
				}
				
			}
			
		}
		// catch fuori dal ciclo perché se non esiste il denominatore di 256, non esiste nemmeno quello degli indici successivi
		catch(ArrayIndexOutOfBoundsException exc) {
			System.out.println("Denominatore inesistente, programma terminato");
		}
		
	}

}
