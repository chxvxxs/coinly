import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Conversion {

    public void showConversion(String base, String target, double value, SearchCoin consulta) {
        String json = consulta.searchCoin(base);
        JsonObject jsonObject = JsonParser.parseString(json).getAsJsonObject();

        // Campo correto da API
        JsonObject rates = jsonObject.getAsJsonObject("conversion_rates");

        if (rates == null) {
            System.out.println("Erro: campo 'conversion_rates' não encontrado na resposta da API.");
            System.out.println("Resposta recebida: " + json);
            return;
        }

        if (!rates.has(target)) {
            System.out.printf("Erro: a moeda de destino '%s' não foi encontrada.%n", target);
            return;
        }

        double rate = rates.get(target).getAsDouble();
        double result = value * rate;

        System.out.printf("O valor %.2f [%s] equivale a %.2f [%s]%n%n",
                value, base, result, target);
    }
}
