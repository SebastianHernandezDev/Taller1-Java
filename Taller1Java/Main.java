package Taller1Java;
import javax.sound.midi.Soundbank;
import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        // Crear una instancia de Scanner para leer datos desde la consola
        Scanner scanner = new Scanner(System.in);
        // Pedir al usuario que ingrese un dato
        System.out.print("Ingrese su nombre: ");
        // Leer una línea de texto
        String nombre = scanner.nextLine();
        // Mostrar los datos ingresados
        System.out.println("Nombre: " + nombre);

        System.out.println("//////////////");
        System.out.println("dame tu primera calificacion: ");
        Double nota1 = scanner.nextDouble();
        System.out.println("dame tu segunda calificacion: ");
        Double nota2 = scanner.nextDouble();
        System.out.println("dame tu tercera calificacion: ");
        Double nota3 = scanner.nextDouble();

        double promedio = ((nota1 + nota2 + nota3) / 3 );
        System.out.println("Tu Promedio es: " + promedio);


        System.out.println("/////////////////////PUNTO DOS//////////////");
        System.out.println("Dame tu nombre: ");
        String Nombree = scanner.nextLine();
        scanner.nextLine();
        System.out.println("Dame tu edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();
        System.out.println("nacionalidad: ");
        String Nacionalidad = scanner.nextLine();

        System.out.println("Cual es tu Ocupacion: ");
        String Ocupacion = scanner.nextLine();

        System.out.println("Cual es tu salario mensual:  $");
        Long Salario = scanner.nextLong();
        scanner.nextLine();


        System.out.println("////INGRESADO A LA BASE DE DATOS:////");
        System.out.println("NOMBRE: "+ Nombree);
        System.out.println("EDAD: "+ edad);
        System.out.println("NACIONALIDAD: "+ Nacionalidad);
        System.out.println("OCUPACION: "+ Ocupacion);
        System.out.println("SALARIO: " + Salario);








        scanner.close();
    }
}
