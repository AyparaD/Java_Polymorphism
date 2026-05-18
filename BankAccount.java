 class BankAccount {
        private double balance;

        BankAccount(double initialBalance) {
            this.balance = initialBalance;
        }

        // Getter
        public double getBalance() {
            return balance;
        }

        // Pul yatırmaq
        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println(amount + " AZN yatırıldı. Balans: " + balance);
            }
        }

        // Pul çıxarmaq
        public void withdraw(double amount) {
            if (amount > balance) {
                System.out.println("❌ Kifayət qədər vəsait yoxdur!");
            } else {
                balance -= amount;
                System.out.println(amount + " AZN çıxarıldı. Balans: " + balance);
            }
        }
    }

    class BankApp {
        public static void main(String[] args) {
            BankAccount acc = new BankAccount(1000);
            acc.deposit(500);
            acc.withdraw(200);
            acc.withdraw(2000); // xəta!
            System.out.println("Son balans: " + acc.getBalance());
        }
    }

