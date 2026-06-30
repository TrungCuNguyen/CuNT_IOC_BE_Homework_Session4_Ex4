package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số lượng phần tử của mảng: ");
        int length = Integer.parseInt(sc.nextLine());
        if (length <= 0) {
            System.err.print("Mảng không có phần tử");
            System.exit(0);
        };
        System.out.println("Nhập các phần tử của mảng: ");
        int[] arr = new int[length];

        for (int i = 0; i < length; i++) {
            arr[i] = Integer.parseInt(sc.nextLine());
        };

        int position = 0; // vị trí cần đặt số chẵn tiếp theo
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                // Dịch chuyển phần tử chẵn về vị trí position
                int temp = arr[i];
                for (int j = i; j > position; j--) {
                    arr[j] = arr[j - 1];
                }
                arr[position] = temp;
                position++;
            }
        };

        System.out.println("Mảng sau khi sắp xếp: ");
        for (int i = 0; i < length; i++) {
            System.out.printf("%d ", arr[i]);
        };
    }
}