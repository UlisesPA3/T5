import java.lang.reflect.Array;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        System.out.println("==== Prueba 1 ====");

        //Famoso Prueba 1
        ArrayList<String> mensaje1 = new ArrayList<>();
        mensaje1.add("Hola mundo");
        mensaje1.add("Buen fin de trimestre");
        mensaje1.add("Todos aprobaremos la UEA de POO");
        Famoso famoso1 = new Famoso(2020, "JPC123", "JPC", 3, mensaje1 );
        System.out.printf("Rating Famoso: %.1f\n", famoso1.calcularRating());
        //Empresa Prueba 1
        Empresa empresa1 = new Empresa(2015, "12345", "empresa1", 5, "Marketing");
        System.out.printf("Rating Empresa: %.1f\n", empresa1.calcularRating());
        //Personal Prueba 1
        Personal personal1 = new Personal(2021, "01234", "eduardo99", 6, "Hola Eduardo, excelente semana.");
        System.out.printf("Rating Personal: %.1f\n", personal1.calcularRating());

        System.out.println("\n==== Prueba 2 ====");

        //Famoso Prueba 2
        ArrayList<String>mensaje2 = new ArrayList<>();
        mensaje2.add("nos vemos en la biblioteca");
        mensaje2.add("utiliza el cubrebocas");
        mensaje2.add("realiza todas tus tareas para aprobar tus UEAs");
        mensaje2.add("cuida la escuela");
        Famoso famoso2 = new Famoso(2018, "uamitoAzc", "UAMito", 10, mensaje2);
        System.out.printf("Rating famoso: %.1f\n", famoso2.calcularRating());
        //Empresa Prueba 2
        Empresa empresa2 = new Empresa(2002, "miEmpresa", "empresa2", 30, "Financiera");
        System.out.printf("Rating Empresa: %.1f\n", empresa2.calcularRating());
        //Personal Prueba 2
        Personal personal2 = new Personal(2023, "carlos789", "carlos95", 0, "¿Te interesa una tarjeta?");
        System.out.printf("Rating Personal: %.1f\n", personal2.calcularRating());
    }
}