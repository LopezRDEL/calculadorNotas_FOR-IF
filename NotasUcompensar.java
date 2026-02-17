package com.mycompany.notasucompensar;

//Autor LopezRDEL

import java.util.Scanner;


public class NotasUcompensar {

    public static void main(String[] args) {
        
        //Variables
        int alumnosReprobados=0, alumnosAprobados = 0;
       
        //Declaramos promedio ya que la nota puede ser decimal
        float promedio, nota, sumNotas = 0; 
        
        //Declaramos Scanner
        Scanner lector = new Scanner(System.in);
        
        System.out.println("Ingrese la nota siendo 0 la mas baja y 5 la mas alta ");
        
        //Ciclo para guardar los estudiantes
        for (int i = 0; i <12 ; i++) {
            //Lugar donde se guardan las notas de los alumnos
            nota = lector.nextInt();
            
            if (nota<= 3 ) {
                alumnosReprobados++;
            } else { 
                alumnosAprobados++;
            }
            
        }
         
        promedio = sumNotas / 12;
        
        
         System.out.println("El promedio del salon es " + promedio );
         System.out.println("El total de alumnos que aprobaron son " + alumnosAprobados );
         System.out.println("El total de alumnos que reprobaron son " + alumnosReprobados );
        
    }
}
