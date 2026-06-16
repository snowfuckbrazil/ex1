package Entities;

public class Account {
    private int number;
    private String holder;
    private double balance;

    public Account(String holder,int number) {
        this.holder = holder;
        this.number = number;
    }
// Primeiro Construtor sem o saldo
    public Account(double initialDeposit,String holder,int number) {
        deposit(initialDeposit);
        this.holder = holder;
        this.number = number;
    }
    // Segundo construtor, já com o saldo

    public String getHolder() {
        return holder;
    }

    public void setHolder(String holder) {
        this.holder = holder;
    }

    public double getBalance() {
        return balance;
    }
    /* apaguei o set/get number porque não pode ser alterado
    * apaguei o set balance pois o saldo do se altera por deposito ou saque */

    public void deposit (double amount){
        balance += amount;
    }
    public void withdraw (double amount){
        balance -= amount + 5.00;
    }

    public String toString(){
        return "Account "
        + number
        + ", holder: "
        + holder
        + ", balance: $"
        + String.format("%.2f", balance);


    }


}
