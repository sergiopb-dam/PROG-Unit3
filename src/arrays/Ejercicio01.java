package arrays;

import java.util.Arrays;
import java.util.Random;

public class Ejercicio01 {

	public static void main(String[] args) {
		// Declaramos un array que contrndrá un rango de 0 a 9 valores
		int[] tablaEnteros = new int[10];

		// Creamos un objeto Random para generar números aleatorios
		Random generadorAleatorio = new Random();

		// Rellenaremos el array con números aleatorios usando un bucle for para
		// recorrer cada posición del mismo
		for (int i = 0; i < tablaEnteros.length; i++) {

			// Generamos un número aleatorio entre 1 y 100
			int numeroAleatorio = generadorAleatorio.nextInt(100) + 1;

			// Asignaremos el número a la posición actual del array
			tablaEnteros[i] = numeroAleatorio;
		}

		// Mostramos el array para verificar el resultado
		System.out.println("El array generado es: " + Arrays.toString(tablaEnteros));

	}

}
