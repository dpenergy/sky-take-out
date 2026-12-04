package com.wudd;

import dto.LoginInfo;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.ParseException;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.StringEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.HashMap;

@SpringBootTest
public class HttpClientTest {
    private static String token = "eyJhbGciOiJIUzI1NiJ9.eyJpc3MiOiJza3ktdGFrZS1vdXQtc2V2ZXIiLCJzdWIiOiIxIiwiaWF0IjoxNzk2MTA2NzkwLCJleHAiOjE3OTYxOTMxOTAsIm5hbWUiOiLnvo7kuL3lpbPlrakifQ.yvA9umziat6gpsIzHLk29CqgO7TzveQ98iFyYNl8lRE";

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGet() throws IOException, ParseException {


        // 1. 创建HttpClient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();

        // 2. 创建请求对象
        HttpGet httpGet = new HttpGet("http://localhost:8080/admi/shop/status");
        httpGet.addHeader("token", token);

        // 3. 发起请求接受结果
        CloseableHttpResponse response = httpClient.execute(httpGet);

        // 4. 处理响应结果
        HttpEntity entity = response.getEntity();
        String res = EntityUtils.toString(entity);
        System.out.println(res);

        response.close();
        httpClient.close();
    }



    @Test
    void testPost() throws IOException, ParseException {
        // http请求使用字节流传递数据，所有的内容都是字节流，最后会被转换成什么样完全看“翻译官”
        // springboot controller层接受请求体时底层是HttpMessageConverter转换字节流中的请全体部分为java对象
        // 具体如何转换有需要根据Content-Type来确定，所以需要设置Content-Type

        //// 1. 创建HttpClient对象
        CloseableHttpClient httpClient = HttpClients.createDefault();

        // 2. 创建请求
        HttpPost httpPost = new HttpPost("http://localhost:8080/admi/login");

        HashMap<String,String> map = new HashMap<>();
        map.put("password","123456");
        map.put("username","admi");

        String loginInfo = objectMapper.writeValueAsString(map);
        //System.out.println(loginInfo);

        StringEntity stringEntity = new StringEntity(loginInfo, ContentType.APPLICATION_JSON);
        httpPost.setEntity(stringEntity);

        // 3. 发起请求
        CloseableHttpResponse response = httpClient.execute(httpPost);

        // 4. 处理响应
        HttpEntity entity = response.getEntity();
        String res = EntityUtils.toString(entity);
        System.out.println(res);

        // 5. 关闭资源
        response.close();
        httpClient.close();
    }

    @Test
    void testObjectMapper() {
        LoginInfo loginInfo = new LoginInfo("wudd","123456","...","老大");
        System.out.println(objectMapper.writeValueAsString(loginInfo));
    }
}
