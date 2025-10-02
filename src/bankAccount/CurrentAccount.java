package bankAccount;

import java.time.LocalDate;

public class CurrentAccount {
    double balance;
    int accountNumber;
    int numAgency;
    LocalDate date;
    boolean active = true;

    public double withdraw(double amount){
        double newBalance = this.balance - amount;
        System.out.println("You withdraw: $" + amount);
        this.balance = newBalance;
        return this.balance;
    }

    public void desactiveAccount(String justification){
        // o algoritimo manipula o atributo para se tornar falso
    }

    public void transfer(CurrentAccount destinyAccount, double amountTransf){

    }

    List consultExtract(LocalDate initDate,LocalDate finalDate){

        return null;
    }

    // metodo que exibe o saldo
    public void consultBalance(){
        System.out.println("You have $" + balance + "in account");
    }

}
