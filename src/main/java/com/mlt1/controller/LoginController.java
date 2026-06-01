package com.mlt1.controller;



import com.mlt1.service.LoginService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {
    @Resource
    private LoginService loginService;

    //跳转到登录界面
    @GetMapping("/")
    public String ToLogin()
    {
        return "login";
    }

    //登录提交接口
    @PostMapping("/login")
    public String ToLogin(@RequestParam String username,
                          @RequestParam String password,
                          Model model)
    {
        String role = loginService.LoginVerify(username, password);
        if(role == null){
            model.addAttribute("msg","账号或密码错误");
            return "login";
        }

        switch (role){
            case "admin":
                return "admin";
            case "doctor":
                return "doctor";
            case "patient":
                return "patient";
            default:
                return "login";
        }
    }
}
