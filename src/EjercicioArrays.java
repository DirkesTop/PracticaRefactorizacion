import java.util.Arrays;
import java.util.List;

public class EjercicioArrays {
    
    public static void main(String[] args) {
    	int numAlumnos = 40;
    	int[] control = new int[numAlumnos];
    	int[] practicas = new int[numAlumnos];
    	float[] calificaciones = new float[numAlumnos];
    	
    	int minNota = 11, maxNota = -1;
    	int indMin = 0, indMax = 0;
    	
    	// 1. Generar notas y buscar el mejor/peor alumno en un solo bucle
        for (int i = 0; i < numAlumnos; i++) {
            control[i] = (int) (Math.random() * 11);
            practicas[i] = (int) (Math.random() * 11);
            calificaciones[i] = (control[i] + practicas[i]) / 2.0f;

            // Buscamos la nota de control más baja y más alta
            if (control[i] < minNota) {
                minNota = control[i];
                indMin = i + 1;
            }
            if (control[i] > maxNota) {
                maxNota = control[i];
                indMax = i + 1;
            }
        }

        // 2. Imprimir los resultados principales
        System.out.println("Mínimo: " + minNota + " (Alumno nº " + indMin + ")");
        System.out.println("Máximo: " + maxNota + " (Alumno nº " + indMax + ")");
        System.out.println("Notas Control: " + Arrays.toString(control));
        System.out.println("Calificaciones Finales: " + Arrays.toString(calificaciones));

        // 3. Estadísticas de tramos (¿Cuántos alumnos hay en cada nota?)
        for (int i = 0; i < 10; i++) {
            int count = 0;
            for (float nota : calificaciones) {
                if (nota > i && nota <= (i + 1)) count++;
            }
            System.out.println("Tramo " + (i + 1) + ": " + (count * 100.0 / numAlumnos) + "%");
        }

        // 4. Listado de alumnos aprobados
        System.out.print("Aprobados (nº lista): ");
        for (int i = 0; i < numAlumnos; i++) {
            if (calificaciones[i] >= 5) {
                System.out.print((i + 1) + " ");
            }
        }
        System.out.println(); // Salto de línea

        // 5. Ejercicio extra: Alumno nº 4
        double[] notasEspecial = new double[40];
        for (int j = 0; j < 31; j++) {
            notasEspecial[j] = (int) (Math.random() * 11);
        }
        notasEspecial[3] = 6; // La posición 4 es el índice 3
        System.out.println("Nota corregida alumno 4: " + notasEspecial[3]);
    }
}
