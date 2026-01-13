import java.io.IOException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);

        ConsultaPelicula consulta =new ConsultaPelicula();
        System.out.println("Escribe el numero de la pelicula que quieres: ");

try {
    var numeroDePelicula =Integer.valueOf( lectura.nextLine());
    Pelicula pelicula = consulta.buscaPelicula(numeroDePelicula );
    System.out.println(pelicula);
    GeneradorDeArchivos generador = new GeneradorDeArchivos();
    generador.guardaGson(pelicula);
}catch (NumberFormatException e){
    System.out.println("Numero no encontrado" + e.getMessage());
} catch (RuntimeException | IOException e){
    System.out.println(e.getMessage());
    System.out.println("Fin aplicacion");
}
}


    }

