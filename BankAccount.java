 class bank {
    int balance=1000;
    void deposit(int amount){
        balance=balance + amount;
    }
}
class savings extends bank{
    void addInterest(){
        balance = balance +100;
    }
    void display(){
        bank b = new bank ();
         System.out.println("Saving Balance:" + balance);
        System.out.println("New Bank Balance:" + super.balance);
         System.out.println("Old Bank Balance:" + b.balance);
}

}
public class BankAccount{
public static void main(String[]args){
    savings S = new savings();
    S.deposit(500);
    S.addInterest();
    S.display();
 }
}
