package bankAccount;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Currency;

public class Person{
    private String name;
    // serve para mudar o tipo da data de string para local dateB
    private LocalDate dateBorn;
    private CurrentAccount account;

    // essa classe será responsavel por formatar um patrão difeerente do formato ISO
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // recebendo "dataBorn" no formato de String no construtor
    public Person(String name, String dateBorn, CurrentAccount account) {
        this.name = name;

        // convertendo data do tipo String (""dd/mm/yy") para LocalDate(yyyy-MM-dd)
        this.dateBorn = LocalDate.parse(dateBorn, formatter);
        this.account = account;
    }

    /// converter data do tipo localDate para string
    public String getDateBorn(){
        return formatter.format(dateBorn);
    }

    // para setar a data, podemos continuar mandando string
    public void setDateBorn(String dateBorn){
        this.dateBorn = LocalDate.parse(dateBorn, formatter);
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public void getDetails() {
        System.out.println(
                "Seu nome é " + this.getName() +
                        ", você nasceu dia " + this.getDateBorn() +
                        " e seu saldo atual é de R$ " + account.balance
        );
    }

}