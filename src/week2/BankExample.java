package week2;

public class BankExample {
    public static void main(String[] args) {
        Bank obj=new Bank();
        obj.deposit(1000);
        obj.checkbalance();
        obj.withdraw(200);
        obj.checkbalance();

    }

    static class Bank {
        int amount;

        void deposit(int a) {
            this.amount = a;
        }

        void checkbalance() {
            System.out.println(amount);
        }

        void withdraw(int b) {
            if (b <= 0) {
                System.out.println("Invalid withdrawal amount.");
            } else if (b > amount) {
                System.out.println("Insufficient balance.");
            } else {
                this.amount -= b;
                System.out.println("Withdrawn: " + b);
            }
        }
    }
}
