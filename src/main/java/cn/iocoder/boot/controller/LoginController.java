package cn.iocoder.boot.controller;

import cn.iocoder.boot.entity.User;
import cn.iocoder.boot.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 登录注册控制器
 */
@Controller
public class LoginController {

    private final UserRepository userRepository;

    public LoginController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ===== 登录页面 =====

    /**
     * 显示登录页面
     * 访问 http://localhost:8080/login
     */
    @GetMapping("/login")
    public String loginPage() {
        return "login";  // 返回 login.html 模板
    }

    // ===== 首页 =====

    /**
     * 显示首页（登录后跳转）
     * 访问 http://localhost:8080/home
     */
    @GetMapping("/home")
    public String homePage() {
        return "home";  // 返回 home.html 模板
    }

    // ===== 注册页面 =====

    /**
     * 显示注册页面
     * 访问 http://localhost:8080/register
     */
    @GetMapping("/register")
    public String registerPage() {
        return "register";  // 返回 register.html 模板
    }

    // ===== 登录接口 =====

    /**
     * 处理登录请求
     */
    @PostMapping("/api/login")
    @ResponseBody
    public Map<String, Object> doLogin(
            @RequestParam String username,
            @RequestParam String password) {

        Map<String, Object> result = new HashMap<>();

        // ===== 1. 参数校验 =====
        if (username == null || username.trim().isEmpty()) {
            result.put("success", false);
            result.put("message", "用户名不能为空");
            return result;
        }

        if (password == null || password.trim().isEmpty()) {
            result.put("success", false);
            result.put("message", "密码不能为空");
            return result;
        }

        // ===== 2. 查询数据库验证用户 =====
        User user;
        try {
            user = userRepository.findByUsername(username);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "用户不存在");
            return result;
        }

        if (user == null) {
            result.put("success", false);
            result.put("message", "用户不存在");
        } else if (user.getPassword().equals(password)) {
            // 登录成功
            result.put("success", true);
            result.put("message", "登录成功，欢迎 " + username + "！");
            result.put("username", username);
            result.put("token", "mock-token-" + System.currentTimeMillis());
        } else {
            result.put("success", false);
            result.put("message", "密码错误，请重新输入");
        }

        return result;
    }

    // ===== 注册接口 =====

    /**
     * 处理注册请求
     */
    @PostMapping("/api/register")
    @ResponseBody
    public Map<String, Object> doRegister(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam(required = false) String email) {

        Map<String, Object> result = new HashMap<>();

        // ===== 1. 参数校验 =====
        if (username == null || username.trim().isEmpty()) {
            result.put("success", false);
            result.put("message", "用户名不能为空");
            return result;
        }

        if (password == null || password.trim().isEmpty()) {
            result.put("success", false);
            result.put("message", "密码不能为空");
            return result;
        }

        if (username.length() < 3 || username.length() > 20) {
            result.put("success", false);
            result.put("message", "用户名长度需在3-20个字符之间");
            return result;
        }

        if (password.length() < 6) {
            result.put("success", false);
            result.put("message", "密码长度不能少于6位");
            return result;
        }

        // ===== 2. 检查用户名是否已存在 =====
        if (userRepository.existsByUsername(username)) {
            result.put("success", false);
            result.put("message", "用户名已存在");
            return result;
        }

        // ===== 3. 保存用户 =====
        User newUser = new User(username, password);
        newUser.setEmail(email);
        int rows = userRepository.save(newUser);

        if (rows > 0) {
            result.put("success", true);
            result.put("message", "注册成功！");
        } else {
            result.put("success", false);
            result.put("message", "注册失败，请重试");
        }

        return result;
    }

    // ===== 退出登录 =====

    @PostMapping("/api/logout")
    @ResponseBody
    public Map<String, Object> logout(@RequestParam(required = false) String username) {
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("message", "已退出登录");
        return result;
    }
}
