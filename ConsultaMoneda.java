
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class ConsultaMoneda {
    private final String API_KEY = "5d27b71427b9414d85d6ebef";

    public Moneda convertir(String monedaOrigen, String monedaDestino, double cantidad) {
        try {
            String urlStr = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/" + monedaOrigen + "/" + monedaDestino;
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                json.append(line);
            }

            JsonObject jsonObject = JsonParser.parseString(json.toString()).getAsJsonObject();
            double tasa = jsonObject.get("conversion_rate").getAsDouble();

            return new Moneda(monedaOrigen, monedaDestino, cantidad, tasa);

        } catch (Exception e) {
            System.out.println("Error al consultar la API: " + e.getMessage());
            return null;
        }
    }
}