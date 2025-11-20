import java.util.Scanner;
public class Bankapp{
    public static void main(String a[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Account holder name:");
        String name =sc.nextLine();
        System.out.println("enter the 4- digt pin:");
        int PIN=sc.nextInt();
        System.out.println("enter initial balance:");
        int Balance=sc.nextInt();
        System.out.println("/n.....................Account created sucessufully!......................");
        System.out.println("/nEnter the pin");
        int EnteredPIN=sc.nextInt();
        if (EnteredPIN != PIN){
            System.out.println(" ❌  Incorect PIN Acwssed Denied");
        }
        System.out.println("/nWelcome"+name+"!");
        int choice;
        do{
            System.out.println("/n..........BANK MENU..............");
            System.out.println("1.Deposit");
            System.out.println("2.Withdraw");
            System.out.println("3.Check Balance");
            System.out.println("4.Exit");
            System.out.println("Enter your choice:");
            choice=sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("Enter amount to deposit:");
                int deposit=sc.nextInt();
                Balance +=deposit;
                System.out.println(" ✔ Amount Deposite is successfully done!");
                break;
            case 2:
                System.out.println("Enter the amount to withdraw:");
                int Withdraw=sc.nextInt();
                if(Withdraw > Balance){
                    System.out.println(" ❌ Insufficient Balance!");
                }else{
                    Balance-=Withdraw;
                    System.out.println("✔ Withdraw is successful!");
                }
                break;
            case 3:
                System.out.println(" 💰 Current Balance:" + Balance);
                break;
            case 4:
                System.out.println("exiting............ thank you!");
            default:
                System.out.println("Invalid Choice! Try Again");
        }
    }
    while(choice != 4);
    sc.close();
    }
  }

    

