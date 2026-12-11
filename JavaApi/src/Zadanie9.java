import org.json.JSONArray;
import org.json.JSONObject;

public class Zadanie9 {
    public static void main(String[] args) throws Exception {
        JSONObject dane = Api.pobierz("https://store.steampowered.com/api/featuredcategories/?cc=pl&l=polish");
        int minimalnyRabat = 75;
        wypisz(dane, minimalnyRabat);
    }

    public static void wypisz(JSONObject dane, int minimalnyRabat) {
        JSONArray gry = dane.getJSONObject("specials").getJSONArray("items");
        for (int i = 0; i < gry.length(); i++) {
            JSONObject gra = gry.getJSONObject(i);
            int rabat = gra.getInt("discount_percent");
            if (rabat >= minimalnyRabat) {
                System.out.println(gra.getString("name") + ": " + rabat + "%");
            }
        }
    }
}
