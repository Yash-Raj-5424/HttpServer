package com.yash.http.parser;

import com.yash.http.model.HttpRequest;

import java.io.BufferedReader;
import java.io.IOException;

public class HttpRequestParser {

    public static HttpRequest parse(BufferedReader reader) throws IOException {

        String requestLine = reader.readLine();     // read the request line

        if(requestLine == null || requestLine.isEmpty()) {
            throw new IllegalArgumentException("Empty HTTP request line");
        }

        String[] parts = requestLine.split("\\s+");

        if(parts.length != 3) {
            throw new IllegalArgumentException("Invalid HTTP request line: " + requestLine);
        }

        HttpRequest request = new HttpRequest(parts[0], parts[1], parts[2]);

        String line;
        while((line = reader.readLine()) != null && !line.isEmpty()){

            String[] headerParts = line.split(":", 2);
            if(headerParts.length != 2) {
                throw new IllegalArgumentException("Invalid HTTP header line: " + line);
            }

            String key = headerParts[0].trim();
            String value = headerParts[1].trim();

            request.addHeader(key, value);
        }
        return request;
    }
}
