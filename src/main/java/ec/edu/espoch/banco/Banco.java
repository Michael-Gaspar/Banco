package ec.edu.espoch.banco;

import ec.edu.espoch.banco.bankDataSource.Accounts;
import ec.edu.espoch.banco.bankObjects.Account;

public class Banco {

    public static void main(String[] args) {
        
        Accounts accounts=new Accounts();
        Account account=new Account(10,5);
        accounts.print(account);
    }
}
