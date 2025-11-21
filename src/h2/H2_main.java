package h2;

public class H2_main {

	public static void main(String[] args) {
		int n = 299; 
		int digits = 0; 
		int[] a = new int[9]; 

		// Anzahl der Ziffern bestimmen
		if (n == 0) {
			digits = 1; // Spezialfall: 0 besteht aus einer Ziffer
		} else {
			int temp = n;
			while (temp > 0) {
				digits++;
				temp /= 10; // Letzte Ziffer abschneiden
			}
		}

		// Ziffern in das Array a speichern (von rechts nach links)
		int index = 8; // Letzte Position im Array
		int temp = n;
		while (temp > 0) {
			a[index] = temp % 10; // letzte Ziffer eintragen
			temp /= 10; // Ziffer entfernen
			index--; // nach links gehen
		}

		/* Ausgabe
		System.out.println("digits = " + digits);
		System.out.print("Array a: ");
		for (int value : a) {
			System.out.print(value + " "); 
		}*/

	}
}
