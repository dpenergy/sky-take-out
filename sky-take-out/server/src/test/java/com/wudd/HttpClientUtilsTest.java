package com.wudd;


import com.wudd.util.HttpClientUtils;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;

@SpringBootTest
public class HttpClientUtilsTest {
    @Test
    void testDoPostHttpClientUtils() {
        HashMap<String,String> map = new HashMap<>();
        map.put("username","admi");
        map.put("password","123456");
        String s = HttpClientUtils.doPost("http://localhost:8080/admi/login", map);
        System.out.println(s);
    }


    @Test
    void testDoGetHttpClientUtils() {
        HashMap<String,String> header = new HashMap<>();
        header.put("token","eyJhbGciOiJIUzI1NiJ9.eyJpc3MiOiJza3ktdGFrZS1vdXQtc2V2ZXIiLCJzdWIiOiIxIiwiaWF0IjoxNzk2MTE0NTA1LCJleHAiOjE3OTYyMDA5MDUsIm5hbWUiOiLnvo7kuL3lpbPlrakifQ.vC6vQyjX7h6ibKK216AOs1rzjhnMuwbfx2ssCu_Rr7E");

        String s = HttpClientUtils.doGet("http://localhost:8080/admi/shop/status", null, header);
        System.out.println(s);
    }
}
