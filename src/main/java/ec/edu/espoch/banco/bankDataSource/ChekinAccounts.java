package ec.edu.espoch.banco.bankDataSource;

import ec.edu.espoch.banco.CuentaBanco.DaoChekinAccount;

public class ChekinAccounts extends Accounts implements DaoChekinAccount{
    
    @Override
  public boolean deposit(float value){ 
        return true;
    }
    
    @Override
    public boolean withdraw(float value){
        return true;
    }
    
    @Override
    public boolean monthlyStatement(){
        return true;
    }
    
    @Override
    public void print(){
        
    }
}
