package ec.edu.espoch.banco.CuentaBanco;

public interface DaoChekinAccount {
   public boolean deposit(float value);
    public boolean withdraw(float value);
    public boolean monthlyStatement();
    public void print();
    
}
