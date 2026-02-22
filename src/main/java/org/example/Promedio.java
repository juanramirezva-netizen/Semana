package org.example;

public class Promedio {
    public static void main(String[] args) {
        int [] A={0,1,2,3,4,5,6,7,8,9};
        int suma=0;
        for (int i = 0; i < A.length; i++) {
            suma = suma + A[i];
        }
        double promedio = (double) suma / A.length;
        System.out.println("El promedio es: " + promedio);
    }
}
