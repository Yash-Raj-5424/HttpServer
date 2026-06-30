package com.yash.http;

import com.yash.http.model.HttpRequest;
import com.yash.http.model.HttpResponse;
import com.yash.http.model.HttpStatus;
import com.yash.http.parser.HttpRequestParser;
import com.yash.http.writer.HttpResponseWriter;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) throws IOException {

        ServerSocket server = new ServerSocket(8080);
        System.out.println("Server started on 8080");

        while(true) {
            Socket client = server.accept();    // a blocking call - waits for a client to connect
            System.out.println("Client Connected");

            BufferedReader reader = new BufferedReader(new InputStreamReader(client.getInputStream()));    // read req
            HttpRequest request = HttpRequestParser.parse(reader);    // parse request
            System.out.println(request);

            HttpResponse response = new HttpResponse(HttpStatus.OK);    // create response
            response.setBody("Hello World");

            OutputStream output = client.getOutputStream();
            HttpResponseWriter.write(response, output);    // write response

            client.close();    // close the client socket
        }


    }
}
