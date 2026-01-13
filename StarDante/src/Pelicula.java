/*Crear una clace Record ya trae en automatico los setter y geters
* aqui se creo directamente los parametros dependiendo de la appi de la pelicula*/

public record Pelicula(String title,
                       int episode_id,
                       String opening_crawl,
                       String director,
                       String producer,
                       String release_date) {
}
