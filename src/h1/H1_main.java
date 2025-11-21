package h1;

public class H1_main {

	public static void main(String[] args) {
		// int-Array deklarieren und initialisieren
        int[] myArray = {5, 6, 7, 10};

        // Array umdrehen
        for (int i = 0; i < myArray.length / 2; i++) {
            int temp = myArray[i];
            myArray[i] = myArray[myArray.length - 1 - i];
            myArray[myArray.length - 1 - i] = temp;
        }
        
	}

}
