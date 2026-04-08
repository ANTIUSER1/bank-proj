package pn.bank.bank_ui_service.controller;


import org.springframework.stereotype.Controller;

@Controller
public class LoginController {

    //@GetMapping("/login")
    public String login() {
        return "login-1";
    }


}