package dic22;

public class Eccezioni1 {

	public static void main(String[] args) {
		int numeri[] = new int[4];
		
		try { // qui dentro scrivo codice che potrebbe lanciare eccezioni e quindi fare crashare il programma
			System.out.println("Prima che l'eccezione sia generata");
			numeri[7] = 10; // provoco l'eccezione di tipo ArrayIndexOutOfBoundsException
			System.out.println("Questo non verrà stampato");
		}
		catch (ArrayIndexOutOfBoundsException exc) { // nel catch dichiaro l'eccezione provocata nel try
			// catturo e gestisco l'eccezione specifica
			System.out.println("Indice dell'array fuori dal range");
		}
		finally { // parte di programma svolta sia che si verifichi l'eccezione, che se il programma procede normalmente
			System.out.println("Dopo che il blocco try-catch è stato attraversato");
		}
		
	}

}