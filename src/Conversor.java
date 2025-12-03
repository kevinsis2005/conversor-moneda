import java.io.FileInputStream;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Properties;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class Conversor {

    private static String API_URL;
    private static String API_KEY;
    private static Gson gson = new Gson();
    private static HttpClient clienteHttp = HttpClient.newHttpClient();

    static {
        try {
            Properties propiedades = new Properties();
            propiedades.load(new FileInputStream("resources/config.properties"));
            API_KEY = propiedades.getProperty("api_key");
            API_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/";
        } catch (IOException e) {
            System.err.println("Error al cargar la API Key: " + e.getMessage());
        }
    }

    public static double convertirMoneda(String codigoOrigen, String codigoDestino, double cantidad) {
        try {
            String urlCompleta = API_URL + codigoOrigen + "/" + codigoDestino;

            HttpRequest solicitud = HttpRequest.newBuilder()
                    .uri(URI.create(urlCompleta))
                    .GET()
                    .build();

            HttpResponse<String> respuesta = clienteHttp.send(solicitud, HttpResponse.BodyHandlers.ofString());

            JsonElement elementoJson = gson.fromJson(respuesta.body(), JsonElement.class);
            JsonObject objetoJson = elementoJson.getAsJsonObject();
            double tipoCambio = objetoJson.get("conversion_rate").getAsDouble();

            double resultado = cantidad * tipoCambio;
            return resultado;
        } catch (IOException | InterruptedException e) {
            System.err.println("Error al realizar la conversión: " + e.getMessage());
            return 0;
        }
    }
}
