import java.util.HashMap;
import java.util.Scanner;

class Data {
    int balance;
}

class AtmMenu{
    Scanner sc = new Scanner(System.in);
    HashMap<Integer, Data> map = new HashMap<>();
    AtmMenu() {
        System.out.println("**********************************************");
        System.out.println("Wellcome to ATM");
        PassCheck();
    }
    public void PassCheck() {
        System.out.println("**********************************************");
        System.out.println("Please Enter your Password");
        int password = sc.nextInt();
        if(map.containsKey(password) == true) {
            System.out.println("Login Successfull");
            Data ob = map.get(password);
            Menu(ob);
        }
        else {
            System.out.println("**********************************************");
            System.out.println("Please Create a Account fitst");
            System.out.println("Give me the new password");
            int newpass = sc.nextInt();
            Data NewObject = new Data();
            map.put(newpass, NewObject);
            Menu(NewObject);
        }
    }

    public void Menu(Data ob) {
        System.out.println("**********************************************");
        System.out.println("1. Balace Cheack");
        System.out.println("2. Diposite Balance");
        System.out.println("3. withdrow Balance");
        System.out.println("4. exit");
         System.out.println("**********************************************");
        int se = sc.nextInt();
        if(se == 1) {
            ShowBalance(ob);
        }
        else if(se == 2) {
            DipositeBalance(ob);
        }
        else if(se == 3) {
            withdrowBalance(ob);
        }
        else if(se == 4) {
            exit();
        }
        else {
            System.out.println("Please Enter the correct items");
            Menu(ob);
        }
    }
    public void ShowBalance(Data ob) {
        System.out.println("Your Current Balance is " +  ob.balance);
        Menu(ob);
    }
    public void DipositeBalance(Data ob) {
        System.out.println("How much Money diposite");
        int taka = sc.nextInt();
        if(taka > 0) {
            ob.balance += taka;
            System.out.println("diposite successfull");
        }
        else {
            System.out.println("Faild");
            System.out.println("Please try again");
        }
        Menu(ob);
    }
    public void withdrowBalance(Data ob) {
        System.out.println("How much Money withdraw");
        int taka = sc.nextInt();
        if(taka >= ob.balance) {
            ob.balance -= taka;
            System.out.println("withdraw successfull");
        }
        else {
            System.out.println("Insufficient Balance");
        }
        Menu(ob);
    }
    public void exit() {
        System.out.println("Thank You*******************************");
    }
       
}

public class ATM {
    public static void main(String[] args) {
        AtmMenu ob = new AtmMenu();

    }
}



