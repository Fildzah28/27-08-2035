import java.util.Scanner;
public class AccountTest {
public static void main(String[]args) { 
    
    System.out.println("=== Banking Hasna ===");
    savingsaccount sa1 = new savingsaccount();
    sa1.name = "Hasna";
    sa1.balance = 1000;
    sa1.deposit(5000);
    sa1.interestRate = 0.03;// 3% per tahun 
    sa1.displayCustomer(0);

   sa1.deposit(500);
   sa1.withdraw(700);
   sa1.calcInterest(); //tambhakan bunga

   System.out.println();

   System.out.println("tabungan amda");
 savingsaccount sa2 = new savingsaccount();
 sa2.name = "banu";
 sa2.balance = 1000;
 sa2.deposit(0);
 sa2.interestRate = 0.03; // 3% per tahun
 sa2.displayCustomer(0);


 sa2.deposit(500);
 sa2.withdraw(700);
 sa2.calcInterest(); //tambahkan bunga 

 System.out.println("Tabungan anda");
SavingsAccount2 e1= new SavingsAccount2();
e1.name = "gita";
e1.balance = 5000;
e1.rate = 0.5;
  }
}
      