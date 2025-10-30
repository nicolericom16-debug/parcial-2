package codigo2.parcial2;

import java.util.Scanner;

public class Codigo2Parcial2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese la cantidad de elementos del array: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] array = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el elemento " + (i + 1) + ": ");
            array[i] = sc.nextLine();
        }

        System.out.println("Array original:");
        mostrarArray(array);

        String[] invertido = invertirArray(array);

        System.out.println("Array invertido:");
        mostrarArray(invertido);
    }

    public static String[] invertirArray(String[] arr) {
        String[] nuevo = new String[arr.length];
        for (int i = 0; i < arr.length; i++) {
            nuevo[i] = arr[arr.length - 1 - i];
        }
        return nuevo;
    }

    public static void mostrarArray(String[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print("\"" + arr[i] + "\"");
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
