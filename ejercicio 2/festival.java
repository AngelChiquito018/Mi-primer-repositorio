import java.util.Scanner;

public class festival{
    public static void main(String[] args){
        Scanner leer = new Scanner(System.in);

        String nombre;
        String peli1 = "Home Alone", peli2 = "Los Croods", peli3 = "Depredador", peli4 = "Cars", peli5 = "La monja", peli6 = "Anabell";
        String peli7 = "Intensamente", peli8 = "Avatar", peli9 = "Jumanji", peli10 = "Angry Birds", peli11 = "El Hombre Araña", peli12 = "Superman";
        int votos, puntaje, CalularPromedio, totales, CalcularPromedio, respuesta;

        do{
            System.out.println("-----Bienvenido al festival-----");
            System.out.println("-----Ingrese su nombre-----");
            nombre = leer.nextLine();
        }while(nombre == "");

        do{
            System.out.println("-----" + nombre + " Ingrese una de las opciones-----");
            System.out.println("1.----Calificar pelicula----");
            System.out.println("2.----Salir----");
            respuesta = leer.nextInt();

            switch(respuesta){
                case 1:
                    System.out.println("----ingrese la coordenada de la pelicula----");
                    System.out.println("---" + peli1 + "---" + peli5 + "-------" + peli9 + "---");
                    System.out.println("---" + peli2 + "---" + peli6 + "--------" + peli10 + "---");
                    System.out.println("---" + peli3 + "---" + peli7 + "---" + peli11 + "---");
                    System.out.println("---" + peli4 + "---------" + peli8 + "---------" + peli12 + "---");

            }

        }while(respuesta != 2);
    }
}