import java.util.Scanner;
class Main {
   static Scanner sc = new Scanner(System.in);
    public static void main(String args[]){
        BankAccount bankAcount = new BankAccount();
        System.out.println("Internetbanka!");

        while (true) {
            System.out.print("\nIzvēlies darbību (1 => pievienot, 2 => izņemt, 3 => balanss, 4 => iziet): ");
            String cmd = sc.nextLine();
            if (cmd.equals("4")) {
                System.out.println("Visu labu!");
                break;
            }

            switch (cmd) {
                case "1":
                    System.out.print("\nIevadiet pievienojamo summu: ");
                    double dep = Double.parseDouble(sc.nextLine());
                    bankAcount.deposited(dep);
                    break;
                case "2":
                    System.out.print("\nIevadiet izņemto summu: ");
                    double wit = Double.parseDouble(sc.nextLine());
                    bankAcount.withdrawal(wit);
                    break;
                case "3":
                    System.out.print("Konta balanss: " + bankAcount.getBalance());
                    break;
                default:
                    System.out.print("Nederīga komanda!");
            }
        }

        sc.close();
    }
}
