import java.util.Scanner;
public class Bai3_SS4_IOC_BE {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap sp luong phan tu cua mang: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];

        System.out.println("Nhap cac phan tu cua mang:");
        for (int i = 0; i < n; i++) {
            System.out.print("Phần tử thứ " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }

        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }
            int temp = arr[maxIndex];
            arr[maxIndex] = arr[i];
            arr[i] = temp;
        }

        System.out.println("Mang sau khi sap xep giam dan:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.print("Nhap so can tim: ");
        int target = scanner.nextInt();

        int linearIndex = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i] == target) {
                linearIndex = i;
                break;
            }
        }

        if (linearIndex != -1) {
            System.out.println("Tim kiem tuyen tinh: So " + target + " co tai vi tri " + linearIndex);
        } else {
            System.out.println("Tim kiem tuyen tinh: Khong tim thay so " + target + " trong mang.");
        }

        int binaryIndex = -1;
        int left = 0;
        int right = n - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                binaryIndex = mid;
                break;
            }

            if (arr[mid] < target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        if (binaryIndex != -1) {
            System.out.println("Tim kiem nhi phan: So " + target + " co tai vi tri " + binaryIndex);
        } else {
            System.out.println("Tim kiem nhi phan: Khong tim thay so " + target + " trong mang.");
        }

        scanner.close();
    }
}
