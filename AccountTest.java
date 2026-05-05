package projetosEmJava;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class AccountTest
{
    public static void main(String[] args)
    {
            // pede para o usuário inserir seu nome (JOptionPane)

        Account account1 = new Account("Jane Green", 50.00);
        Account account2 = new Account("John Blue", -7.53);

            // exibe saldo inicial de cada objeto
        String name = JOptionPane.showInputDialog("What is your name?",
            account1.getName(), account1.getBalance());
        String name = JOptionPane.showInputDialog("%s balance: $%.2f%n%n",
            account2.getName(), account2.getBalance());

            // cria um Scanner para obter entrada a partir da janela de comando
        Scanner input = new Scanner(System.in);

        System.out.print("Enter deposit amount for account1: ");
        double depositAmount = input.nextDouble();
        System.out.printf("%nadding %.2f to account1 balance%n%n",
            depositAmount);
        account1.deposit(depositAmount);

            // exibe os saldos
        String message = String.format(
        "Welcome, %s, to Java Programming!%n%s balance: $%.2f%n%s balance: $%.2f%n%n",
        account1.getName(), account1.getBalance(), account2.getName(), account2.getBalance());
        

        System.out.print("Enter deposit amount for account2: ");
        depositAmount = input.nextDouble();
        System.out.printf("%nadding %.2f to account2 balance%n%n",
            depositAmount);
        account2.deposit(depositAmount);

            // exibe os saldos finais
        System.out.printf("%s balance: $%.2f%n",
            account1.getName(), account1.getBalance());
        System.out.printf("%s balance: $%.2f%n",
            account2.getName(), account2.getBalance());
        }
    }
