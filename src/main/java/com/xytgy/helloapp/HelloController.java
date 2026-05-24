package com.xytgy.helloapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 简单的 Hello 控制器
 */
@RestController
public class HelloController {

    /**
     * 响应 /hello 路径的 GET 请求
     * @return 字符串 "ok"
     */
    @GetMapping("/hello")
    public String hello() {
        // 返回简单的 "ok" 响应
        return "ok-v2";
    }
}
