package com.yash.http.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class HttpRequest {

    private String method;
    private String path;
    private String version;
    private final Map<String, String> headers = new LinkedHashMap<>();

    public HttpRequest(String method, String path, String version) {
        this.method = method;
        this.path = path;
        this.version = version;
    }

    public void addHeader(String key, String value) {
        headers.put(key, value);
    }

    public String getMethod() {
        return method;
    }

    public String getPath() {
        return path;
    }

    public String getVersion() {
        return version;
    }

    public Map<String, String> getHeaders(String key) {
        return headers;
    }

    @Override
    public String toString() {
        return "HttpRequest {" +
                "method='" + method + "\'\n" +
                ", path='" + path + "\'\n" +
                ", version='" + version + "\'\n" +
                ", headers=" + headers +
                '}';
    }
}
