package com.wudd.util;

import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.classic.methods.HttpUriRequestBase;
import org.apache.hc.client5.http.config.ConnectionConfig;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.entity.UrlEncodedFormEntity;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManagerBuilder;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.NameValuePair;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.StringEntity;
import org.apache.hc.core5.http.message.BasicNameValuePair;
import org.apache.hc.core5.net.URIBuilder;
import org.apache.hc.core5.util.TimeValue;
import org.apache.hc.core5.util.Timeout;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * 基于 Apache HttpClient 5 封装的 HTTP 工具类
 */
public final class HttpClientUtils {

    private static final Logger log = LoggerFactory.getLogger(HttpClientUtils.class);

    private static final int MAX_CONN_TOTAL = 100;
    private static final int MAX_CONN_PER_ROUTE = 20;
    private static final long CONNECT_TIMEOUT_MS = 5_000L;
    private static final long SOCKET_TIMEOUT_MS = 10_000L;
    private static final long CONNECTION_REQUEST_TIMEOUT_MS = 5_000L;
    private static final long RESPONSE_TIMEOUT_MS = 10_000L;
    private static final long IDLE_CONN_EVICT_SECONDS = 30L;

    private static final CloseableHttpClient HTTP_CLIENT = createHttpClient();

    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                HTTP_CLIENT.close();
            } catch (IOException e) {
                log.warn("Failed to close HttpClient on shutdown", e);
            }
        }, "httpclient-shutdown-hook"));
    }

    // 不允许构造对象
    private HttpClientUtils() {}

    private static CloseableHttpClient createHttpClient() {
        ConnectionConfig connectionConfig = ConnectionConfig.custom()
                .setConnectTimeout(Timeout.ofMilliseconds(CONNECT_TIMEOUT_MS))
                .setSocketTimeout(Timeout.ofMilliseconds(SOCKET_TIMEOUT_MS))
                .build();

        PoolingHttpClientConnectionManager connectionManager = PoolingHttpClientConnectionManagerBuilder.create()
                .setDefaultConnectionConfig(connectionConfig)
                .setMaxConnTotal(MAX_CONN_TOTAL)
                .setMaxConnPerRoute(MAX_CONN_PER_ROUTE)
                .build();

        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectionRequestTimeout(Timeout.ofMilliseconds(CONNECTION_REQUEST_TIMEOUT_MS))
                .setResponseTimeout(Timeout.ofMilliseconds(RESPONSE_TIMEOUT_MS))
                .build();

        return HttpClients.custom()
                .setConnectionManager(connectionManager)
                .setDefaultRequestConfig(requestConfig)
                .evictExpiredConnections()
                .evictIdleConnections(TimeValue.ofSeconds(IDLE_CONN_EVICT_SECONDS))
                .build();
    }

    // ==================== GET 请求 ====================

    /**
     * 发送无参 GET 请求
     *
     * @param url 请求地址
     * @return 响应体字符串
     */
    public static String doGet(String url) {
        return doGet(url, null, null);
    }

    /**
     * 发送带查询参数的 GET 请求
     *
     * @param url    请求地址
     * @param params 查询参数（拼接在 URL 后面）
     * @return 响应体字符串
     */
    public static String doGet(String url, Map<String, String> params) {
        return doGet(url, params, null);
    }

    /**
     * 发送带查询参数和自定义请求头的 GET 请求
     *
     * @param url     请求地址
     * @param params  查询参数
     * @param headers 自定义请求头（如 token）
     * @return 响应体字符串
     */
    public static String doGet(String url, Map<String, String> params, Map<String, String> headers) {
        HttpGet httpGet = new HttpGet(buildUri(url, params));
        applyHeaders(httpGet, headers);
        return execute(httpGet);
    }

    // ==================== POST 请求 ====================

    /**
     * 发送无参 POST 请求
     *
     * @param url 请求地址
     * @return 响应体字符串
     */
    public static String doPost(String url) {
        return doPost(url, null, null);
    }

    /**
     * 发送表单格式（application/x-www-form-urlencoded）的 POST 请求
     *
     * @param url    请求地址
     * @param params 表单参数
     * @return 响应体字符串
     */
    public static String doPost(String url, Map<String, String> params) {
        return doPost(url, params, null);
    }

    /**
     * 发送带自定义请求头的表单格式 POST 请求
     *
     * @param url     请求地址
     * @param params  表单参数
     * @param headers 自定义请求头
     * @return 响应体字符串
     */
    public static String doPost(String url, Map<String, String> params, Map<String, String> headers) {
        HttpPost httpPost = new HttpPost(buildUri(url, null));
        applyHeaders(httpPost, headers);

        if (params != null && !params.isEmpty()) {
            // 手动简单处理为JSON格式的字符串
            Set<String> keys = params.keySet();
            StringBuilder sb = new StringBuilder();
            sb.append("{");
            for (String key : keys) {
                String val = params.get(key);
                sb.append("\"").append(key).append("\":\"").append(val).append("\",");
            }
            sb.deleteCharAt(sb.length() - 1); // 删除尾巴的逗号
            sb.append("}");
            String jsonStrBody = sb.toString();
            httpPost.setEntity(new StringEntity(jsonStrBody, ContentType.APPLICATION_JSON));
        }

        // 这个是glm-5.3-flash给出的方式，但是没有设置Content-Type所以不能被服务器解析，所以自己用简单方式重写写了一下，可能存在隐患所以先保留原始方式

        //if (params != null && !params.isEmpty()) {
        //    List<NameValuePair> formParams = new ArrayList<>(params.size());
        //    for (Map.Entry<String, String> entry : params.entrySet()) {
        //        if (entry.getKey() != null && entry.getValue() != null) {
        //            formParams.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
        //        }
        //    }
        //    if (!formParams.isEmpty()) {
        //        httpPost.setEntity(new UrlEncodedFormEntity(formParams, StandardCharsets.UTF_8));
        //    }
        //}

        return execute(httpPost);
    }

    /**
     * 发送 JSON 格式（application/json）的 POST 请求
     *
     * @param url      请求地址
     * @param jsonBody JSON 字符串请求体
     * @return 响应体字符串
     */
    public static String doPostJson(String url, String jsonBody) {
        return doPostJson(url, jsonBody, null);
    }

    /**
     * 发送带自定义请求头的 JSON 格式 POST 请求
     *
     * @param url      请求地址
     * @param jsonBody JSON 字符串请求体
     * @param headers  自定义请求头
     * @return 响应体字符串
     */
    public static String doPostJson(String url, String jsonBody, Map<String, String> headers) {
        HttpPost httpPost = new HttpPost(buildUri(url, null));
        applyHeaders(httpPost, headers);

        if (jsonBody != null) {
            httpPost.setEntity(new StringEntity(jsonBody, ContentType.APPLICATION_JSON));
        }

        return execute(httpPost);
    }

    // ==================== 内部辅助方法 ====================

    private static URI buildUri(String url, Map<String, String> params) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("Request URL must not be null or blank");
        }
        try {
            // URL：统一资源定位符    URI：统一资源标识符
            URIBuilder uriBuilder = new URIBuilder(url, StandardCharsets.UTF_8);
            if (params != null && !params.isEmpty()) {
                for (Map.Entry<String, String> entry : params.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        uriBuilder.addParameter(entry.getKey(), entry.getValue());
                    }
                }
            }
            return uriBuilder.build();
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Invalid request URL: " + url, e);
        }
    }

    private static void applyHeaders(HttpUriRequestBase request, Map<String, String> headers) {
        if (headers == null || headers.isEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                request.setHeader(entry.getKey(), entry.getValue());
            }
        }
    }

    private static String execute(HttpUriRequestBase request) {
        try {
            return HTTP_CLIENT.execute(request, response -> {
                int statusCode = response.getCode();
                HttpEntity entity = response.getEntity();
                String body = entity != null ? EntityUtils.toString(entity, StandardCharsets.UTF_8) : "";
                if (statusCode >= 400) {
                    log.warn("HTTP {} {} returned status {}: {}", request.getMethod(), request.getRequestUri(), statusCode, body);
                }
                return body;
            });
        } catch (IOException e) {
            throw new UncheckedIOException("HTTP " + request.getMethod() + " request failed: " + request.getRequestUri(), e);
        }
    }
}
