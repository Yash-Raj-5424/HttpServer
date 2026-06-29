package com.yash.http;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws IOException {

        ServerSocket server = new ServerSocket(8080);
        System.out.println("Server started on 8080");

        while(true) {
            Socket client = server.accept();    // a blocking call that waits for a client to connect
            System.out.println("Client Connected");

            BufferedReader reader = new BufferedReader(new InputStreamReader(client.getInputStream()));    // read the request from the client
            String line;
            while(!(line = reader.readLine()).isEmpty()) {    // read the request line by line until we reach a blank line
                System.out.println(line);    // print the request to the console
            }

            OutputStream output = client.getOutputStream();    // write the response to the client
            output.write("HTTP/1.1 200 OK\r\n".getBytes());    // write the status line
            output.write("Content-Length: 13\r\n".getBytes());    // write the content length header
            output.write("\r\n".getBytes());    // write a blank line to indicate the end of the headers
            output.write("Hello World!".getBytes());    // write the response body

            output.flush();    // flush the output stream
            client.close();    // close the client socket
        }


    }
}
