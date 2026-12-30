public class Account {
    
    private String name;
    private String accountNumber;
    private double balance;

    public Account(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        if (balance < 0){
            System.out.println("Please check your Account Balance");
            this.balance = 0.0;
        }else{
            this.balance = balance;
        }
        
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }
    
    public boolean deposit(double amount){
        if(amount <= 0){
            System.out.println("Please check your deposit amount");
            return false;
        }else{
            balance += amount;
        }
        return true;
    }
    
    public boolean withdraw(double amount){
        if(amount <= 0){
            System.out.println("Please can't withdraw this amount");
            return false;
        }else{
            if(amount > balance){
                System.out.println("Insufficient balance");
                return false;
            }else{
                balance -= amount;
            }
            
        }
        return true;
    }
    
    
}
