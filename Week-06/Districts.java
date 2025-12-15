import java.util.Scanner;

class Districts {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        String[] districts = {"Morang", "Kathmandu", "Kaski", "Sindhuli"};

        for (int i = 0; i < districts.length; i++) {
            System.out.println(districts[i]);
        }

        System.out.print("Enter number of districts: ");
        int n = sc.nextInt();
        sc.nextLine();   

        String[] newDistricts = new String[n];

        
        for (int i = 0; i < n; i++) {
            newDistricts[i] = sc.nextLine();
        }

        System.out.println("\nUpdated District list.");
        for (int i = 0; i < newDistricts.length; i++) {
            System.out.println(newDistricts[i]);
        }
        sc.close();
    }
}
