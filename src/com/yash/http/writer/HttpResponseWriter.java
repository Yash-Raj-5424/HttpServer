package com.yash.http.writer;

import com.yash.http.model.HttpResponse;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class HttpResponseWriter {

    private static final String HTTP_VERSION = "HTTP/1.1";
    private static final String CRLF = "\r\n";

    public static void write(HttpResponse response, OutputStream output) throws IOException {
        StringBuilder responseBuilder = new StringBuilder();

        responseBuilder.append(HTTP_VERSION)
                .append(" ")
                .append(response.getStatus().getCode())
                .append(" ")
                .append(response.getStatus().getReasonPhrase())
                .append(CRLF)
                .append("Content-Length: ")
                .append(response.getBody().getBytes(StandardCharsets.UTF_8).length)
                .append(CRLF)
                .append(CRLF)
                .append(response.getBody())
                .append(CRLF);

        output.write(responseBuilder.toString().getBytes(StandardCharsets.UTF_8));
        output.flush();

        // add protocol headers - content length, connection

        // write application headers

        // blank line

        // write body

        // flush


    }
}
