
package ec.edu.espoch.banco.bankDataSource;

import ec.edu.espoch.banco.bankObjects.Account;

public class Accounts {
    public boolean deposit(Account account, float value){ 
        float newBalance =account.getBalance() + value;
        account.getBalance();
        
        return true;
    }
    
    public boolean withdraw(float value){
        return true;
    }
    
    private float calculateInterest(){
        return 0.0f;
    }
    
    public boolean monthlyStatement(){
        return true;
    }
    
    public void print(Account account){
        System.out.println("Saldo" + account.getBalance());
        System.out.println("Numero Depositos:"+ account.getNumberOfDeposits());
        System.out.println("");
    }
}
