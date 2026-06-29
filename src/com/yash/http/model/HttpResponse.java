package com.yash.http.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class HttpResponse {

    private HttpStatus status;
    private final Map<String, String> headers = new LinkedHashMap<>();
    private String body;

    public HttpResponse(HttpStatus status){ // don't want to keep the status as null
        this.status = status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getBody() {
        return body;
    }

    public Map<String, String> getHeaders() {
        return headers;
    }

    public void addHeader(String key, String value) {
        headers.put(key, value);
    }
}
