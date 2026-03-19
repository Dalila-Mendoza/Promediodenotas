
package com.mycompany.promediodenotas;

public class Promediodenotas {
    public static double calcularPromedio(double nota1, double nota2, double nota3) {
    double suma = nota1 + nota2 + nota3;
    double promedio = suma / 3;
    return promedio;
}   
    public static void main(String[] args) {
        
        double notaHistoria = 7.5;
        double notaIngles = 9.0;
        double notaCiencias = 10;
        
        double promedioFinal = calcularPromedio(notaHistoria, notaIngles, notaCiencias);
    
        System.out.printf("Las notas son: %.1f (Historia), %.1f (Ingles), %.1f (Ciencias)%n", notaHistoria, notaIngles, notaCiencias);
        
        System.out.printf(" El promedio final es: %.3f", promedioFinal);
    
    } 
}
