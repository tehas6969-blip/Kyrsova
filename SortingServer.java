import java.io.*;
import java.net.*;

public class SortingServer {
    public static void main(String[] args) {
        int port = 12345;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Сервер обробки масивів запущено на порту " + port);
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Підключено клієнта: " + clientSocket.getInetAddress());
             
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Помилка сервера: " + e.getMessage());
        }
    }
}

class ClientHandler implements Runnable {
    private Socket socket;
    public ClientHandler(Socket socket) { this.socket = socket; }

    @Override
    public void run() {
        try (ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream())) {
            
            int[] array = (int[]) in.readObject();
            SortingStrategy strategy = (SortingStrategy) in.readObject();

            System.out.println("Виконання " + strategy.getName() + " для " + socket.getInetAddress());

            long startTime = System.nanoTime();
            strategy.sort(array);
            long endTime = System.nanoTime();

            out.writeObject(array);
            out.writeLong((endTime - startTime) / 1_000_000);
            out.flush();

        } catch (Exception e) {
            System.err.println("Помилка зв'язку: " + e.getMessage());
        }
    }
}




