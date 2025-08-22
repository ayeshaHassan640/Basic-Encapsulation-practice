package LabTask01.EncapsulationPractice;

public class BankAcc {
    private double balance;
    public void setDeposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("deposited" + amount);
        }
    }
        public void setWithdraw(double amount) {
            if (amount > 0 && balance >= amount) {
                balance -= amount;
                System.out.println("Withdrew: " + amount);
            }
            }
            public double getBalance(){
            return balance;
            }
        }
