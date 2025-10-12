import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;

public class BankAccount {
    private String nameOvner;
    private int balance;
    private LocalDateTime openingDate;
    private boolean blockCheck;
    private String number;

    public BankAccount(String nameOvner){
        this.nameOvner = nameOvner;
        this.balance = 0;
        this.openingDate = LocalDateTime.now();
        this.blockCheck = false;
        this.number = generateAccountNumber();
    }
    private String generateAccountNumber() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            sb.append(random.nextInt(10)); // цифра от 0 до 9
        }
        return sb.toString();
    }

    public boolean deposit (int amount){
        if(amount <= 0 || blockCheck == true){
            return false;
        }
        balance += amount;
        return true;
    }
    
    public boolean withdraw (int amount){
        if(balance < amount || amount <= 0 || blockCheck == true){
            return false;
        }
        balance -= amount;
        return true;
    }

    public boolean transfer (BankAccount otherAccount, int amount){
        if (blockCheck || otherAccount.getBlockCheck() || amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        otherAccount.balance += amount;
        return true;
    } 

    public String getNameOvner(){
        return nameOvner;
    }

    public int getBalance(){
        return balance;
    }

    public LocalDateTime getOpeningDate(){
        return openingDate;
    }

    public boolean getBlockCheck(){
        return blockCheck;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "number='" + number + '\'' +
                ", nameOwner='" + nameOvner + '\'' +
                ", balance=" + balance +
                ", openingDate=" + openingDate +
                ", blockCheck=" + blockCheck +
                '}';
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true; 
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount that = (BankAccount) o;
        return Objects.equals(number, that.number); 
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }
}
