import java.util.Scanner;

public class BinarySearchPort {

    public static int binarySearch(int[] ports, int target) {
        int low = 0;
        int high = ports.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (ports[mid] == target) {
                return mid;
            } else if (ports[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] ports = {21, 22, 25, 53, 80, 110, 143, 443, 3306};

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter port number: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Port not found");
            scanner.close();
            return;
        }
        int target = scanner.nextInt();

        int index = binarySearch(ports, target);

        if (index != -1) {
            System.out.println("Port found!");
            System.out.println("Port Number: " + target);
            System.out.println("Position: " + (index + 1));
        } else {
            System.out.println("Port not found");
        }

        scanner.close();
    }
}
