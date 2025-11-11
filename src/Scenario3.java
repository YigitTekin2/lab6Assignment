import java.util.Random;

public class Scenario3 {

    public static void main(String[] args) {
        Random rand = new Random();

        String[] weatherArray = {
                "Sunny", "Sunny", "Sunny", "Sunny",
                "Cloudy", "Cloudy", "Cloudy",
                "Rainy", "Rainy",
                "Stormy"
        };

        int sunnyCount = 0;
        int cloudyCount = 0;
        int rainyCount = 0;
        int stormyCount = 0;

        int totalDays = 1_000_000;

        for (int i = 0; i < totalDays; i++) {
            int index = rand.nextInt(weatherArray.length);
            String weather = weatherArray[index];

            switch (weather) {
                case "Sunny":
                    sunnyCount++;
                    break;
                case "Cloudy":
                    cloudyCount++;
                    break;
                case "Rainy":
                    rainyCount++;
                    break;
                case "Stormy":
                    stormyCount++;
                    break;
            }
        }
        System.out.println("=== Weather Simulation Results ===");
        System.out.printf("Sunny:  %d (%.2f%%)%n", sunnyCount, (sunnyCount * 100.0 / totalDays));
        System.out.printf("Cloudy: %d (%.2f%%)%n", cloudyCount, (cloudyCount * 100.0 / totalDays));
        System.out.printf("Rainy:  %d (%.2f%%)%n", rainyCount, (rainyCount * 100.0 / totalDays));
        System.out.printf("Stormy: %d (%.2f%%)%n", stormyCount, (stormyCount * 100.0 / totalDays));
    }
}

