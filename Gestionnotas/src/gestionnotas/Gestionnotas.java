package gestionnotas;

public class Gestionnotas {

     // Método principal del programa
    public static void main(String[] args) {
       
        // Arreglo que almacena las notas de los estudiantes
        int[] notasEstudiantes = {4, 5, 3, 4, 2};
       
        // Arreglo bidimensional que almacena las notas por asignatura
        int [][] notasporAsignatura = {
            {4, 5, 3, 4, 2},
            {5, 4, 4, 3, 5},
            {3, 3, 4, 5, 4}
        };
         // Se calcula el promedio de las notas
        double promedio = calcularPromedio(notasEstudiantes);
        
          System.out.println("Programa de gestion de notas: " + promedio);
        
         // Se muestra la nota máxima y mínima
        mostrarMaxMin(notasEstudiantes);
        
         // Se muestran las notas por asignatura
        imprimirNotas(notasporAsignatura);
    }
    
   // Método que calcula el promedio de las notas
    public static double calcularPromedio(int[] notas) {
        
        int suma = 0;
        
        for (int nota : notas) {
            
            suma = suma + nota;
  
         }
   
         return (double) suma / notas.length;
     }   
    // Método que muestra la nota máxima y mínima
         public static void mostrarMaxMin (int[ ] notas) {
           
             int maximo = notas[0];
             int minimo = notas[0];
             
             for (int nota : notas) {
                 
                 if (nota > maximo){
                     maximo = nota;
                 }
                 
                 if (nota < minimo) {
                     minimo = nota;
                 }        
         }
         
        System.out.println("Nota maxima: " + maximo);
        System.out.println("Nota minima: " + minimo);
      }
         
         // Método que imprime las notas por asignatura
        public static void imprimirNotas(int[ ][ ] notas) {
            
            System.out.println( "Notas por asignatura: ");
            
            for (int i = 0; i < notas.length; i ++) {
                System.out.print("Asignatura " + (i + 1) + ": ");
                
                for (int j = 0; j < notas[i].length; j++) {
                
                System.out.print(notas[i][j] + " ");
            }
                
                System.out.println();
            }
        }
}
