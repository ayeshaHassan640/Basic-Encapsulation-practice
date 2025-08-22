package LabTask01.EncapsulationPractice;

public class TestBank {
    public static void main(String[] args) {
        BankAcc acc = new BankAcc();
        acc.setDeposit(1000);    // valid
        acc.setWithdraw(1500);   // invalid (not enough money)
        acc.setWithdraw(500);    // valid
        System.out.println("final balance=" + acc.getBalance());

    }
}

