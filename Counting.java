public class Counting {
        public static void main(String[] args) {

            // A: 1-dən 10-a — artan
            System.out.print("Artan: ");
            for (int i = 1; i <= 10; i++) {
                System.out.print(i + " ");
            }

            System.out.println(); // yeni sətir

            // B: 10-dan 1-ə — azalan (geriyə sayım)
            System.out.print("Azalan: ");
            for (int i = 10; i >= 1; i--) {
                System.out.print(i + " ");
            }
        }
    }
