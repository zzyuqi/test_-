package cn.iocoder.boot.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * Java HTTP 请求示例教程
 * 本类演示了使用原生 HttpURLConnection 发送各种HTTP请求
 */
@RestController
@RequestMapping("/api/examples")
public class HttpExamplesController {

    // ==================== 基础示例 ====================

    /**
     * 示例1：最简单的 GET 请求
     * 访问 http://localhost:8080/api/examples/1-get
     */
    @GetMapping("/1-get")
    public Map<String, Object> example1_Get() {
        Map<String, Object> result = new HashMap<>();

        try {
            // 1. 创建 URL 对象，指定请求地址
            URL url = new URL("https://jsonplaceholder.typicode.com/posts/1");

            // 2. 打开连接，得到 HttpURLConnection 对象
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            // 3. 设置请求方法（GET是默认的，这里显式写出来）
            connection.setRequestMethod("GET");

            // 4. 设置超时时间（单位：毫秒）
            connection.setConnectTimeout(5000);   // 连接超时：5秒
            connection.setReadTimeout(5000);       // 读取超时：5秒

            // 5. 获取响应状态码
            int statusCode = connection.getResponseCode();

            // 6. 读取响应内容
            StringBuilder response = new StringBuilder();
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8)
            );
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // 7. 关闭连接
            connection.disconnect();

            // 返回结果
            result.put("success", true);
            result.put("statusCode", statusCode);
            result.put("response", response.toString());

        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }

        return result;
    }

    /**
     * 示例2：带请求头的 GET 请求
     * 演示如何设置请求头，如 User-Agent、Authorization 等
     */
    @GetMapping("/2-get-with-headers")
    public Map<String, Object> example2_GetWithHeaders() {
        Map<String, Object> result = new HashMap<>();

        try {
            URL url = new URL("https://jsonplaceholder.typicode.com/posts/1");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            // ===== 设置请求头 =====
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");           // 模拟浏览器
            connection.setRequestProperty("Accept", "application/json");          // 期望返回JSON
            connection.setRequestProperty("Authorization", "Bearer your-token");  // 认证令牌

            int statusCode = connection.getResponseCode();

            StringBuilder response = new StringBuilder();
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8)
            );
            while ((reader.readLine()) != null) {
                // 简化处理
            }
            reader.close();
            connection.disconnect();

            result.put("success", true);
            result.put("statusCode", statusCode);
            result.put("message", "请求头设置成功，请查看控制台输出");

        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }

        return result;
    }

    /**
     * 示例3：POST 请求发送 JSON 数据
     * 这是最常用的接口调用方式
     */
    @PostMapping("/3-post-json")
    public Map<String, Object> example3_PostJson(@RequestBody Map<String, String> body) {
        Map<String, Object> result = new HashMap<>();

        try {
            URL url = new URL("https://jsonplaceholder.typicode.com/posts");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");

            // ===== 关键：设置 Content-Type =====
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setRequestProperty("Accept", "application/json");

            // ===== 启用输出流（POST请求需要写入请求体） =====
            connection.setDoOutput(true);

            // ===== 构造 JSON 请求体 =====
            String jsonBody = body != null ?
                "{\"title\":\"测试标题\",\"body\":\"测试内容\",\"userId\":1}" :
                "{\"title\":\"测试标题\",\"body\":\"测试内容\",\"userId\":1}";

            // ===== 写入请求体 =====
            OutputStream os = connection.getOutputStream();
            os.write(jsonBody.getBytes(StandardCharsets.UTF_8));
            os.flush();
            os.close();

            // ===== 获取响应 =====
            int statusCode = connection.getResponseCode();

            StringBuilder response = new StringBuilder();
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8)
            );
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            connection.disconnect();

            result.put("success", true);
            result.put("statusCode", statusCode);
            result.put("response", response.toString());

        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }

        return result;
    }

    /**
     * 示例4：POST 表单数据（application/x-www-form-urlencoded）
     * 常用于登录、提交表单等场景
     */
    @PostMapping("/4-post-form")
    public Map<String, Object> example4_PostForm() {
        Map<String, Object> result = new HashMap<>();

        try {
            URL url = new URL("https://jsonplaceholder.typicode.com/posts");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");

            // ===== 设置表单内容的 Content-Type =====
            connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");

            connection.setDoOutput(true);

            // ===== 构造表单数据（key=value&key=value格式） =====
            String formData = "title=测试标题&body=测试内容&userId=1";

            OutputStream os = connection.getOutputStream();
            os.write(formData.getBytes(StandardCharsets.UTF_8));
            os.flush();
            os.close();

            int statusCode = connection.getResponseCode();

            StringBuilder response = new StringBuilder();
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8)
            );
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            connection.disconnect();

            result.put("success", true);
            result.put("statusCode", statusCode);
            result.put("response", response.toString());

        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }

        return result;
    }

    /**
     * 示例5：上传文件（multipart/form-data）
     * 这是文件上传的标准方式
     */
    @PostMapping("/5-upload-file")
    public Map<String, Object> example5_UploadFile() {
        Map<String, Object> result = new HashMap<>();
        result.put("message", "此示例需要真实文件上传，请查看源码理解原理");
        result.put("contentType", "multipart/form-data");
        result.put("note", "multipart/form-data 是二进制数据上传的标准格式，包括文件上传和大的数据提交");
        return result;
    }

    /**
     * 示例6：处理接口响应状态码
     * 演示如何判断请求是否成功，以及处理各种HTTP状态码
     */
    @GetMapping("/6-status-codes")
    public Map<String, Object> example6_StatusCodes() {
        Map<String, Object> result = new HashMap<>();

        try {
            // 测试不同状态码的URL
            URL url = new URL("https://httpbin.org/status/200");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            int statusCode = connection.getResponseCode();
            String responseMessage = connection.getResponseMessage();

            // ===== 根据状态码判断结果 =====
            String statusDescription;
            if (statusCode >= 200 && statusCode < 300) {
                statusDescription = "✅ 成功 - 请求被成功接收、理解和处理";
            } else if (statusCode >= 300 && statusCode < 400) {
                statusDescription = "🔄 重定向 - 需要进一步操作才能完成请求";
            } else if (statusCode >= 400 && statusCode < 500) {
                statusDescription = "❌ 客户端错误 - 请求有语法错误或无法完成";
            } else if (statusCode >= 500) {
                statusDescription = "🚫 服务器错误 - 服务器处理请求时发生错误";
            } else {
                statusDescription = "⚠️ 未知状态码";
            }

            result.put("success", statusCode >= 200 && statusCode < 300);
            result.put("statusCode", statusCode);
            result.put("responseMessage", responseMessage);
            result.put("description", statusDescription);

            // ===== 常见状态码参考 =====
            Map<String, String> commonCodes = new HashMap<>();
            commonCodes.put("200", "OK - 请求成功");
            commonCodes.put("201", "Created - 资源创建成功");
            commonCodes.put("400", "Bad Request - 请求语法错误");
            commonCodes.put("401", "Unauthorized - 未认证");
            commonCodes.put("403", "Forbidden - 无权限");
            commonCodes.put("404", "Not Found - 资源不存在");
            commonCodes.put("500", "Internal Server Error - 服务器内部错误");
            result.put("commonCodes", commonCodes);

            connection.disconnect();

        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }

        return result;
    }

    /**
     * 示例7：处理超时
     * 演示如何设置连接超时和读取超时
     */
    @GetMapping("/7-timeout")
    public Map<String, Object> example7_Timeout() {
        Map<String, Object> result = new HashMap<>();

        try {
            // 使用一个会超时的URL（设置很短的timeout）
            URL url = new URL("https://httpbin.org/delay/10");  // 故意延迟10秒
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            // ===== 设置超短超时时间 =====
            connection.setConnectTimeout(2000);  // 连接超时：2秒
            connection.setReadTimeout(2000);     // 读取超时：2秒

            int statusCode = connection.getResponseCode();
            result.put("statusCode", statusCode);
            result.put("message", "请求完成");

            connection.disconnect();

        } catch (Exception e) {
            String errorMessage = e.getMessage();
            result.put("success", false);
            result.put("error", errorMessage);

            // 判断是否是超时错误
            if (errorMessage.contains("timeout") || errorMessage.contains("Timeout")) {
                result.put("isTimeout", true);
                result.put("tip", "超时错误：服务器响应太慢，请检查网络或增加超时时间");
            }
        }

        return result;
    }

    /**
     * 示例8：下载图片或文件
     * 演示如何获取二进制数据（如图片）
     */
    @GetMapping("/8-download-image")
    public Map<String, Object> example8_DownloadImage() {
        Map<String, Object> result = new HashMap<>();

        try {
            URL url = new URL("https://httpbin.org/image/png");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "image/png");

            int statusCode = connection.getResponseCode();

            if (statusCode == 200) {
                // ===== 获取内容长度（文件大小） =====
                int contentLength = connection.getContentLength();
                String contentType = connection.getContentType();

                // ===== 读取二进制数据 =====
                byte[] data = connection.getInputStream().readAllBytes();

                result.put("success", true);
                result.put("statusCode", statusCode);
                result.put("contentType", contentType);
                result.put("contentLength", contentLength);
                result.put("dataLength", data.length);
                result.put("note", "实际项目中可将 data 写入文件保存");
            }

            connection.disconnect();

        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }

        return result;
    }

    /**
     * 示例9：访问需要代理的网络
     * 演示如何在企业内网中设置代理
     */
    @GetMapping("/9-proxy")
    public Map<String, Object> example9_Proxy() {
        Map<String, Object> result = new HashMap<>();
        result.put("message", "代理示例需要在真实代理环境中测试");
        result.put("codeExample",
            "// 设置代理（如果需要）\n" +
            "Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(\"proxy-host\", 8080));\n" +
            "HttpURLConnection connection = (HttpURLConnection) url.openConnection(proxy);"
        );
        return result;
    }

    /**
     * 示例10：一个完整的实战案例
     * 调用聚合数据天气API（示例）
     */
    @GetMapping("/10-real-case")
    public Map<String, Object> example10_RealCase() {
        Map<String, Object> result = new HashMap<>();

        try {
            // 这里以 httpbin.org 作为示例，它会返回我们发送的请求信息
            // 实际项目中这里会是你真实的API地址
            URL url = new URL("https://httpbin.org/get?city=北京&date=2024-01-01");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("User-Agent", "JavaHttpDemo/1.0");
            connection.setRequestProperty("Accept", "application/json");

            int statusCode = connection.getResponseCode();

            StringBuilder response = new StringBuilder();
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8)
            );
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            connection.disconnect();

            // ===== 实际项目中的处理逻辑 =====
            // 1. 解析JSON响应
            // 2. 转换为业务对象
            // 3. 进行业务处理

            result.put("success", true);
            result.put("statusCode", statusCode);
            result.put("apiResponse", response.toString());
            result.put("tip", "实际项目中，你需要替换为真实的API地址和参数");

        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
        }

        return result;
    }
}