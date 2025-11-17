import java.util.Scanner;

public class GarageBillingApp {
    public static void main(String[] args){
        GarageService garageService = new GarageService();
        Scanner sc = new Scanner(System.in);
        System.out.println("------------------------Bhulku Garage Service------------------------");
        while(true){
            System.out.println("1. Add customer");
            System.out.println("2. Display Services");
            System.out.println("3. Exit");
            System.out.print("Enter your choice :");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.println("Enter Customer name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter phone number: ");
                    String phoneNumber = sc.next();
                    System.out.println("Enter car Number: ");
                    String carNumber = sc.next();
                    System.out.println("Enter car Model: ");
                    String carModel = sc.next();
                    garageService.addCustomer(name,phoneNumber,carNumber,carModel);
                    break;
                case 2:
                    System.out.println("Enter car number: ");
                    String carNo = sc.next();
                    garageService.createInvoice(carNo);
                    break;
                case 3:
                    System.out.println("Exiting.... Thank you");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again....");
            }
        }
    }
}
