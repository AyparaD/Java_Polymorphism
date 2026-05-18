class EmployeeSalary {
        protected double salary;

    EmployeeSalary(double salary) {
            this.salary = salary;
        }

        double calculateBonus() {
            return salary * 0.10; // default: 10%
        }
    }

    class Developers extends EmployeeSalary {
        Developers(double salary) { super(salary); }

        @Override
        double calculateBonus() {
            return salary * 0.20; // 20%
        }
    }

    class Managers extends EmployeeSalary {
        Managers(double salary) { super(salary); }

        @Override
        double calculateBonus() {
            return salary * 0.50; // 50%
        }
    }

    class Main {
        public static void main(String[] args) {
            EmployeeSalary emp = new Managers(5000);
            System.out.println("Bonus: " + emp.calculateBonus());

            EmployeeSalary dev = new Developers(4000);
            System.out.println("Developer bonusu: " + dev.calculateBonus());
        }
    }
