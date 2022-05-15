package tcp;

import commands.*;
import database.Database;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.SocketException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

class ClientThread extends Thread {
    private final Socket socket;
    public static String userName = null;
    private String raspuns = null;

    private boolean stopp = true;

    public ClientThread(Socket socket) throws IOException {
        this.socket = socket;
    }

    public void run() {
        try (
                PrintWriter out =
                        new PrintWriter(socket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()))) {

                while (stopp) {

                    String request = null;

                    // Get the request from the input stream: client → server
                    request = in.readLine();

                    // Send the response to the output stream: server → client
                    raspuns = "Server received the request ... ";

                        // stop or implement the command
                        if (request.compareTo("stop") == 0) {
                            stopp = false;
                            userName = null;
                            raspuns = "Server stopped";
                            SimpleServer.stop = false;
                        } else commandImplement(request);

                        out.println(raspuns);
                        out.flush();
                }
            } catch (IOException e) {
                System.err.println("Communication error... " + e);
            } finally {
                    try {
                        socket.close(); // or use try-with-resources
                    } catch (IOException e) {
                        System.err.println(e);
                    }
            }
    }

    private void commandImplement(String request) {

        Database.createConnection();

        if (request.contains(" ")) {
            String[] arr = request.split(" ", 2);
            String command = arr[0];
            String theRest = arr[1];

            System.out.println("\n" + "Executing : " + command + "\n");

            if (command.compareTo("register") == 0) {
                try {
                    Register.create(theRest);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                stopp = false;
            }
            if (command.compareTo("login") == 0) {
                // Implement a timeout for a connection (a number of minutes).
                // If the server does not receive any command
                // from a logged in client in the specified period of time,
                // it will terminate the connection.
                try {
                    this.socket.setSoTimeout(10*1000);
                } catch (SocketException e) {
                    e.printStackTrace();
                }

                try {
                    Integer login = Login.findByName(theRest);
                    if (login != null){
                        userName = theRest;
                        stopp = true;
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (command.compareTo("friend") == 0) {

                if(userName != null){

                    boolean stop = true;
                    while (stop) {

                        // get a name of a friend from the given list
                        String name;
                        if (theRest.contains(" ")) {
                            String[] friend = theRest.split(" ", 2);
                            name = friend[0];
                            theRest = friend[1];
                        }
                        else {
                            name = theRest;
                            stop = false;
                        }

                        // search the name of the friend in the database
                        // if the name of the friend is found
                        // we add the friendship
                        try {
                            Integer existUser = Friend.searchFriend(name);
                            if (existUser != null){
                                Friend.addFriend(userName, name);
                                Friend.addFriend(name, userName);
                            }
                        } catch (SQLException e) {
                            e.printStackTrace();
                        }
                    }
                }
                else raspuns = "You are not login !!!";
            }
            if (command.compareTo("send") == 0) {

                if(userName != null){
                    List<String> friends = new ArrayList();
                    try {
                        friends = Send.searchFriends(userName);
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }

                    for (String friend : friends){
                        try {
                            Send.addMessage(userName, friend, theRest);
                        } catch (SQLException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }

        if (request.compareTo("read") == 0) {

            System.out.println("\n" + "Executing : " + request + "\n");

            if(userName != null){
                try {
                    raspuns = Read.readMessage(userName);
                    Read.deleteMessage(userName);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }

        Database.closeConnection();
    }
}