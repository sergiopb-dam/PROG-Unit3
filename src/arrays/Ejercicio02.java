package arrays;

import java.util.Scanner;

public class Ejercicio02 {
	public static void main(String[] args) {

		// Preparamos la herramienta (Scanner) para poder leer lo que escribas en el
		// teclado
		Scanner scanner = new Scanner(System.in);

		// Creamos una "cajonera" (array) llamada 'numeros' con espacio reservado para
		// guardar exactamente 5 números decimales
		double[] numeros = new double[5];

		// Iniciamos un contador 'i' en 0 y repetiremos el bloque mientras 'i' sea menor
		// que 5 (es decir: 0, 1, 2, 3, 4)
		for (int i = 0; i < 5; i++) {

			// Escribimos en la consola un mensaje pidiendo el número, indicando cuál toca
			// (sumamos 1 a i para que el usuario vea 1 en vez de 0)
			System.out.print("Por favor, introduce el número decimal " + (i + 1) + ": ");

			// Esperamos a que el usuario escriba un número decimal y lo guardamos
			// directamente en el cajón 'i' de nuestro array
			numeros[i] = scanner.nextDouble();
		}
		
		// Syso para que quede mas bonito :D
		System.out.println();
		
		// Hacemos un salto de línea estético para separar la entrada de la salida
		System.out.println("Los números introducidos son: ");

		// Volvemos a iniciar un contador desde 0 para recorrer la cajonera desde el
		// principio hasta el último hueco
		for (int i = 0; i < 5; i++) {

			// Vamos al cajón número 'i', sacamos el valor que hay dentro y lo mostramos en
			// la pantalla
			System.out.println("En la posición " + i + " está el número: " + numeros[i]);
		}
	}
}