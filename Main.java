import java.io.FileReader;
import java.util.*;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class Main {

    public static double calculateC(String filename) {
        try {
            JSONParser parser = new JSONParser();
            JSONObject json = (JSONObject) parser.parse(new FileReader(filename));

            JSONObject keys = (JSONObject) json.get("keys");
            long k = (long) keys.get("k");

            ArrayList<Integer> xList = new ArrayList<>();
            ArrayList<Double> yList = new ArrayList<>();

            for (Object keyObj : json.keySet()) {
                String key = (String) keyObj;
                if (key.equals("keys")) continue;

                int x = Integer.parseInt(key);
                JSONObject point = (JSONObject) json.get(key);
                int base = Integer.parseInt((String) point.get("base"));
                String value = (String) point.get("value");
                double y = Long.parseLong(value, base);

                xList.add(x);
                yList.add(y);
            }

            double c = 0;
            for (int i = 0; i < k; i++) {
                double term = yList.get(i);
                for (int j = 0; j < k; j++) {
                    if (i != j) {
                        term *= (0.0 - xList.get(j)) / (xList.get(i) - xList.get(j));
                    }
                }
                c += term;
            }

            return Math.round(c);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println("Output for Testcase 1: " + (long) calculateC("testcase1.json"));
        System.out.println("Output for Testcase 2: " + (long) calculateC("testcase2.json"));
    }
}
