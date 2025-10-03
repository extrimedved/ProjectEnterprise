
public class App {
    public static void main(String[] args) throws Exception {
        BankAccount bankAcc1 = new BankAccount("Паша");
        BankAccount bankAcc2 = new BankAccount("Петя");

        System.out.println("НАЧАЛО ПРОГРАММЫ");

        System.out.println("Пополнение кошелька Паши:");
        
        boolean testDepos = bankAcc1.deposit(100);

        if(testDepos){
            System.out.println("Пополнение произошло успешно");
            System.out.println("Теперь у Паши на счете: " + bankAcc1.getBalance());
        }
        else{
            System.out.println("Пополнение провалено");
        }

        System.out.println("Снятие с кошелька Паши:");

        boolean testWithdraw = bankAcc1.withdraw(10);
        if(testWithdraw){
            System.out.println("Снятие с кошелька произошло успешно");
            System.out.println("Теперь у Паши на счете: " + bankAcc1.getBalance());
        }
        else{
            System.out.println("Снятие с кошелька провалено");
        }

        System.out.println("Перевод денег со счета Паши на счет Пети:");

        boolean testTransfer = bankAcc1.transfer(bankAcc2, 80);
        if(testWithdraw){
            System.out.println("Перевод произошол успешно");
            System.out.println("Теперь у Паши на счете: " + bankAcc1.getBalance());
            System.out.println("У Пети на счете: " + bankAcc2.getBalance());
        }
        else{
            System.out.println("Перевод провалено");
        }

        System.out.println("Создали еще один счет (тот же владелец, но номер другой)");
        BankAccount bankAcc3 = new BankAccount("Паша");
        
        System.out.println(bankAcc3);

        System.out.println("Проверка 1 и 2 счета: " + bankAcc1.equals(bankAcc2));
        System.out.println("Проверка 1 и 3 счета: " + bankAcc1.equals(bankAcc3));

        // Для проверки сделаем ссылку на acc1
        BankAccount bankAcc4 = bankAcc1;
        System.out.println("Проверка одинаковых счетов: " + bankAcc1.equals(bankAcc4));
    }
}
