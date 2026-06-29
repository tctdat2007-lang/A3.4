import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;

public class TemperatureReader {
    public static void main(String[] args) {
        try {
            URL url = new URL("https://users.metropolia.fi/~jarkkov/temploki.csv");
            BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()));

            String line = reader.readLine();
            String[] headers = line.split(";");

            int timeIndex = -1;
            int temperatureIndex = -1;

            for (int i = 0; i < headers.length; i++) {
                if (headers[i].equals("Aika")) {
                    timeIndex = i;
                }
                if (headers[i].equals("UlkoTalo")) {
                    temperatureIndex = i;
                }
            }

            double sum = 0;
            int count = 0;

            line = reader.readLine();

            while (line != null) {
                String[] parts = line.split(";");

                if (parts[timeIndex].startsWith("01.01.2023")) {
                    double temperature = Double.parseDouble(parts[temperatureIndex].replace(",", "."));
                    sum = sum + temperature;
                    count++;
                }

                line = reader.readLine();
            }

            reader.close();

            if (count > 0) {
                System.out.println("Average temperature: " + (sum / count));
            } else {
                System.out.println("No data found.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}