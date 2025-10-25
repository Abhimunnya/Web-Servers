
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;

public class Server {
    
    public void run() throws IOException, UnknownHostException{
        int port = 8010;
        ServerSocket socket = new ServerSocket(port);
        socket.setSoTimeout(20000);
        while(true){
            System.out.println("Server is listening on port: "+port);
            Socket acceptedConnection = socket.accept();
            System.out.println("Connected to "+acceptedConnection.getRemoteSocketAddress());
            PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream(), true);
            BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));
            toClient.println("Hello World from the server");
        }
    }

    public static void main(String[] args){
        Server server = new Server();
        try{
            server.run();
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }

}

// Server is listening on port: 8010
// Connected to /127.0.0.1:69295                      (O/P)
// Server is listening on port: 8010
// java.net.SocketTimeoutException: Accept timed out




// ✅ Explanation:

// Server is listening on port: 8010 → Your server is waiting for clients.

// Connected to /127.0.0.1:69295 → A client successfully connected once! (so your code works!)

// Accept timed out → After waiting for 20 seconds (because of socket.setSoTimeout(20000)), no new client connected, so the server printed this timeout exception.

// This timeout is normal and harmless — it just means:

// “I waited 20 seconds for a client, no one came, so I threw a timeout.”














// import java.io.*;
// import java.net.*;

// public class Server {

//     public void run() throws IOException {
//         int port = 8010;
//         ServerSocket serverSocket = new ServerSocket(port);
//         System.out.println("Server started on port: " + port);

//         while (true) {
//             Socket clientSocket = serverSocket.accept();
//             System.out.println("Connected to " + clientSocket.getRemoteSocketAddress());

//             BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
//             PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

//             // Read the HTTP request (but ignore its details for now)
//             String line;
//             while ((line = in.readLine()) != null && !line.isEmpty()) {
//                 System.out.println(line);
//             }

//             // Send HTTP response
//             String response = "<html><body><h1>Hello from Java Server</h1></body></html>";
//             out.println("HTTP/1.1 200 OK");
//             out.println("Content-Type: text/html; charset=UTF-8");
//             out.println("Content-Length: " + response.length());
//             out.println();
//             out.println(response);

//             clientSocket.close();
//         }
//     }

//     public static void main(String[] args) {
//         try {
//             new Server().run();
//         } catch (IOException e) {
//             e.printStackTrace();
//         }
//     }
// }
