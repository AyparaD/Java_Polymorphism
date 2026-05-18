public class TemperatureAnalysis {
        public static void main(String[] args) {

            double[] temperatures = {28.5, 31.2, 29.0, 33.4, 27.8, 30.1, 26.5};

            double sum = 0;
            for (int i = 0; i < temperatures.length; i++) {
                sum += temperatures[i];

                if (temperatures[i] > 30) {
                    System.out.println("Gün " + (i+1) + ": "
                            + temperatures[i] + "°C — İsti gün! 🌡️");
                }
            }

            double average = sum / temperatures.length;
            System.out.printf("Həftəlik ortalama: %.1f°C%n", average);
        }
    }

