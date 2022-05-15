package tcp;

import database.Database;
import svg.Draw;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class SimpleServer {
    // Define the port on which the server is listening
    public static final int PORT = 8100;
    public static boolean stop = true;

    public SimpleServer() {

        ServerSocket serverSocket = null ;
        try {
            serverSocket = new ServerSocket(PORT);

            // draw the representation of the social network
            Database.createConnection();
            Draw.drawSVG();
            Database.closeConnection();

            while (stop) {

                // will not create a new game if someone already
                // gave the command "stop"
                if (stop) {
                    System.out.println("Waiting for a client ...");
                    Socket socket = serverSocket.accept();

                    // Execute the client's request in a new thread
                    new ClientThread(socket).start();
                }

                System.out.println("Close  " + SimpleServer.stop);
            }
        } catch (IOException e) {
            System.err.println("Ooops... " + e);
        } finally {
            try {
                serverSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main ( String [] args ) {
        SimpleServer server = new SimpleServer ();
    }
}
