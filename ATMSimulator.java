import java.util.Scanner;
public class ATMSimulator
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        double balance=10_000, totalWithdrawn=0,totalDeposited=0;
        int pin=0,transactionCount=0;
        final int correctpin=1234;
        for(int i=1;i<=3;i++)
        {
            System.out.println("");
            System.out.print("Enter your PIN: ");
            pin=sc.nextInt();
            System.out.println("");
            if(pin==correctpin)
            {
                System.out.println("Authentication successful!");
                break;
            }
            
            else
            {
                System.out.println("Incorrect pin. "+(3-i)+" chances left");
            }
        }
        if(pin!=correctpin){
            System.out.println("You have entered pin incorrectly 3 times");
            sc.close();
            return;
        }
        while(true)
        {
            System.out.println();
            System.out.println("Menu:");
            System.out.println("1. Balance enquiry");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println(" ");
            System.out.print("Enter choice: ");
            int choice=sc.nextInt();
            System.out.println();
            switch(choice)
            {
                case 1 -> System.out.println("Available balance: "+balance);
                case 2 -> 
                {
                    System.out.print("Enter amount to deposit: ");
                    double amt=sc.nextDouble();
                    if(amt>0)
                    {
                        if(amt%100==0)
                        {
                            balance+=amt;

                            System.out.println("Deposited "+amt+" rs successfully!");
                            System.out.println("Available balance: "+balance);
                            totalDeposited+=amt;
                            transactionCount++;
                        }
                        else
                        {
                            System.out.println("Enter amount in multiples of 100.");
                        }
                    }
                    else
                    {
                        System.out.println("Invalid amount.");
                    }
                }
                case 3 -> 
                {
                    System.out.print("Enter amount to withdraw: ");
                    double amt=sc.nextDouble();
                    if(amt>0)
                    {
                        if(amt>balance)
                        {
                            System.out.println("Insufficient balance.");
                        }
                        else
                        {
                            if(amt%100==0)
                            {
                                if(balance-amt<500){
                                    System.out.println("Minimum balance violation");
                                }
                                else
                                {
                                    
                                    if(totalWithdrawn+amt<=20_000)
                                    {
                                        balance-=amt;
                                        System.out.println("Amount withdrawn successfully!");
                                        System.out.println("Available balance: "+balance);
                                        totalWithdrawn+=amt;
                                        transactionCount++;
                                    }
                                    else
                                    System.out.println("Session withdrawl limit exceeded");
                                }
                            }
                            else
                            {
                                System.out.println("Enter amount in multiples of 100.");
                            }
                        }
                    }
                    else
                    {
                        System.out.println("Invalid amount.");
                    }
                    
                }
                case 4 -> 
                {
                    
                    System.out.println("---------- SESSION SUMMARY ----------");
                    System.out.println("Total deposited: Rs. "+totalDeposited);
                    System.out.println("Total Withdrawn: Rs. "+totalWithdrawn);
                    System.out.println("Successful transactions: "+transactionCount);
                    System.out.println("Final balance: Rs. "+balance);
                    System.out.println("------------------------------------");
                    System.out.println("Thank you for choosing our ATM!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}