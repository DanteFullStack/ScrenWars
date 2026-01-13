/*https://docs.oracle.com/en/java/javase/21/docs/api/java.net.http/java/net/http/HttpRequest.html
* ese es el url de la documentacion para sacr el request de la api*/

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaPelicula {

    //aqui es para que el usuario elija su numero de pelicula
//y se agregue al url es decir que sea modificado
//rewsive como parametro el numero de pelicula del usuario

    public Pelicula buscaPelicula(int numeroDePelicula){

 /*aqui se crea la direccion para pedir las pelicula
 * a internet, agregar el url de postman */

        URI direccion = URI.create("https://swapi.py4e.com/api/films/" + numeroDePelicula + "/");
    HttpClient client = HttpClient.newHttpClient();
    HttpRequest request = HttpRequest.newBuilder()
            .uri(direccion) // se llama la direccion con el numero de pelicula del usuario
            .build();
//tambien se saco de la documentacion

        try {
            HttpResponse<String>  response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), Pelicula.class);
        } catch (Exception e) {
            throw new RuntimeException("no encontre esta pelicula");
        }
        /*el Gson se tiene que agregar, se va a files luego a proyect structures
* y se elige depndens y jar*/

    }
}
