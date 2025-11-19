package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;


@Controller
public class cnt {
    @Autowired
    UserRepository ur;

    @GetMapping("/r")
    String m1() {
        return "register";
    }
    @PostMapping("/register")
    String m2(String username,String email,String password ,Model model){


System.out.println("name---------"+username);
System.out.println("email---------"+email);
System.out.println("password---------"+password);
model.addAttribute("name",username);
model.addAttribute("email",email);
model.addAttribute("password",password);
User u = new User();
u.setname(username);
u.setemail(email);
u.setpassword(password);
ur.save(u);

 return "home";

    }
    @GetMapping("/log")
    String m4()
    {
        return"login" ;   
    }

    @GetMapping("/del")
    String m6(){
        return "delete";

    }
    @GetMapping("/upd")
    String m8(){
        return "update";

    }

@PostMapping("/login")
String m3(String username,String password)
{
 User x=this.ur.findByusername(username);
 if(x!=null && x.getPassword().equals(password))
 {
    return "home";

 }
 return "login";
}
@PostMapping("/del")
    String m5(String email,String password){
         User x = this.ur.findByemail(email);
         if(x!=null && x.getPassword().equals(password))
         {
            this.ur.delete(x);

            return "home";
         }
         return "delete";
        
        }
        @PostMapping("/upd")
        String m7(String email,String password,String newname)
        {
            User x=this.ur.findByemail(email);
            if(x!=null && x.getPassword().equals(password)){
                x.setname(newname);
                this.ur.save(x);
                return "home";

            }
            return "upd";

    }
    }


