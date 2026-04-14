import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Perro miPerro = new Perro("Lulu", 6, "Golden Retriever");
        Gato miGato = new Gato("Violetta", 1, true);
        int opcion;
        do{
            System.out.println("1. Mostrar sonido.");
            System.out.println("2. Mostrar info.");
            System.out.println("3. Salir.");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1 -> {
                    System.out.println("Escoja una opcion (Perro / gato)");
                    String mas = sc.next();
                    switch (mas.toLowerCase()){
                        case "perro" ->{
                            miPerro.hacerSonido();
                        }
                        case "gato"-> {
                            miGato.hacerSonido();
                        }
                    }
                }
                case 2 -> {
                    System.out.println("Mostrar info de Perro / Gato");
                    String mas = sc.next();
                    switch (mas.toLowerCase()){
                        case "perro" -> {
                            miPerro.mostrarInfo();
                        }
                        case "gato" -> {
                            miGato.mostrarInfo();
                        }
                    }
                }
                case 3 -> {
                    System.out.println("bye bye!");
                }
                default -> {
                    System.out.println("opcion incorrecta.");
                }
            }
        }while (opcion != 3);
    }
}