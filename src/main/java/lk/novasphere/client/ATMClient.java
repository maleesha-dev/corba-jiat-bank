package lk.novasphere.client;

import BankingApp.Account;
import BankingApp.AccountHelper;
import org.omg.CORBA.ORB;
import org.omg.CosNaming.NamingContextExt;
import org.omg.CosNaming.NamingContextExtHelper;

import java.util.Scanner;

public class ATMClient {

    public static void main(String[] args) {

        ORB orb = ORB.init(args, null);

        try {
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            Account account = AccountHelper.narrow(ncRef.resolve_str("Bank"));

            Scanner sc = new Scanner(System.in);
            System.out.println("Enter your account ID: ");
            String accountID = sc.nextLine();

            boolean running = true;

            while (running) {
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Exit");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("Current Balance: " + account.getBalance(accountID));
                        break;

                    case 2:
                        System.out.println("Enter amount to deposit: ");
                        double amount = sc.nextDouble();
                        account.deposit(accountID, amount);
                        System.out.println("Deposit successful");
                        System.out.println("Current Balance: " + account.getBalance(accountID));
                        break;

                    case 3:
                        System.out.println("Enter amount to withdraw: ");
                        double withdrawAmount = sc.nextDouble();
                        account.withdraw(accountID, withdrawAmount);
                        System.out.println("Withdraw successful");
                        System.out.println("Current Balance: " + account.getBalance(accountID));
                        break;

                    case 4:
                        System.out.println("Exit Program");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice");
                }
            }
            sc.close();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
