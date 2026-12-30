import java.util.Scanner;

public class LinearSearchIP {

    public static int linearSearch(String[] ipAddresses, String target) {
        for (int i = 0; i < ipAddresses.length; i++) {
            if (ipAddresses[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        String[] ipAddresses = {
            "192.168.1.15", "192.168.1.10", "192.168.1.25",
            "192.168.1.12", "192.168.1.20"
        };

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter IP address: ");
        String target = scanner.nextLine().trim();

        int index = linearSearch(ipAddresses, target);

        if (index != -1) {
            System.out.println("Device found!");
            System.out.println("IP Address: " + target);
            System.out.println("Position: " + (index + 1));
        } else {
            System.out.println("Device not found in the network");
        }

        scanner.close();
    }
}
