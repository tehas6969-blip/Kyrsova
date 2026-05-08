import java.io.*;
import java.net.*;
import java.util.Scanner;

public class SortingClient {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 12345;

        try (Socket socket = new Socket(host, port);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
             Scanner scanner = new Scanner(System.in)) {

            System.out.print("Введіть кількість елементів масиву: ");
            int n = scanner.nextInt();
            int[] array = new int[n];
            for (int i = 0; i < n; i++) array[i] = (int) (Math.random() * 1000);

            System.out.println("Доступні алгоритми: 1 - Bubble Sort, 2 - Quick Sort");
            int choice = scanner.nextInt();
            SortingStrategy strategy = (choice == 1) ? new BubbleSortStrategy() : new QuickSortStrategy();

            out.writeObject(array);
            out.writeObject(strategy);
            out.flush();

            int[] result = (int[]) in.readObject();
            long duration = in.readLong();

            System.out.println("Сервер повернув результат за " + duration + " мс.");
            if (n <= 15) {
                System.out.print("Результат: ");
                for (int x : result) System.out.print(x + " ");
                System.out.println();
            }

        } catch (Exception e) {
            System.err.println("Помилка підключення: " + e.getMessage());
        }
    }
}