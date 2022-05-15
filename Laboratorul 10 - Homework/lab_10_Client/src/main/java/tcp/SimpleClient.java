package tcp;

import org.jetbrains.annotations.NotNull;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.Socket;
import java.util.Scanner;

public class SimpleClient {

    public static void main (String[] args) throws IOException {

        String serverAddress = "127.0.0.1"; // The server's IP address
        int PORT = 8100; // The server's port

        try (
                Socket socket = new Socket(serverAddress, PORT);
                PrintWriter out =
                        new PrintWriter(socket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()))) {


            boolean stop = true;

            while (stop) {

                Scanner keyboard = new Scanner(System.in);
                System.out.println("\n" + "Enter an command :");
                String command = keyboard.nextLine();

                if (command.compareTo("exit") == 0) {
                    stop = false;
                }
                else {
                    if(verifyCommandExist(command))
                    {
                        // Send a request to the server
                        out.println(command);

                        // Wait the response from the server ("Hello World!")
                        String response = in.readLine();
                        System.out.println(response);
                    }
                    else {
                        System.out.println("Wrong command, write again!");
                    }
                }
            }
        } catch (ConnectException e) {
            System.err.println("No server listening... " + e);
        }
    }

    private static void sendCommand(String command) throws IOException{

        String serverAddress = "127.0.0.1"; // The server's IP address
        int PORT = 8100; // The server's port

        try (
                Socket socket = new Socket(serverAddress, PORT);
                PrintWriter out =
                        new PrintWriter(socket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()))) {

            // Send a request to the server
            out.println(command);

            // Wait the response from the server ("Hello World!")
            String response = in.readLine();
            System.out.println(response);

        } catch (ConnectException e) {
            System.err.println("No server listening... " + e);
        }
    }

    private static boolean verifyCommandExist(@NotNull String commandKeyboard){

        if(commandKeyboard.contains(" ")){

            String[] arr = commandKeyboard.split(" ", 2);
            String command = arr[0];

            if (command.compareTo("register") == 0) {
                return true;
            }
            if (command.compareTo("login") == 0) {
                return true;
            }
            if (command.compareTo("friend") == 0) {
                return true;
            }
            if (command.compareTo("send") == 0) {
                return true;
            }
        }

        if (commandKeyboard.compareTo("read") == 0) {
            return true;
        }
        if (commandKeyboard.compareTo("stop") == 0) {
            return true;
        }

        return false;
    }

}
