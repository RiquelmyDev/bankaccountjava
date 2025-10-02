package bankAccount;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        CurrentAccount account = new CurrentAccount();

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your date of birth: ");
        String dateBorn = input.nextLine();
        Person user = new Person(name, dateBorn, account);

        int option;

        do {

            System.out.println("___RSV BANK___");
            System.out.println("___________________________");
            System.out.println("1- Details about the account");
            System.out.println("2- Withdraw");
            System.out.println("3- View Balance");
            System.out.println("4- Transfer Money");
            System.out.println("5- Extract");
            System.out.println("6- Cancel account");
            System.out.println("Choise: ");
            option = input.nextInt();

            switch(option){
                case 1:
                    user.getDetails();
                    break;
                case 2:
                    account.withdraw(500);
                    break;
                case 3:
                    account.consultBalance();
                    break;

                 case 4:

                     break;

                 case 5:

                     break;

                 case 6:

                     break;




                default: System.out.println("Invalid option!");
                    break;
            }
        }   while(option != -1);

        input.close();
    }
}
