package com.ujiuye.controller;

import com.ujiuye.domain.User;
import com.ujiuye.exceptions.InnertalException;
import com.ujiuye.service.IUserService;
import com.ujiuye.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin
@RequestMapping("user")
public class UserController {

    @Autowired
    private IUserService userService;

    @PostMapping("/register")
    public String register(@RequestBody User user) throws InnertalException {
        userService.save(user);
        return "注册成功!";
    }

    @PostMapping("/login")
    public User login(@RequestBody User user, HttpServletRequest request,
                                     HttpServletResponse response) throws InnertalException {
        System.out.println(user);
        List<User> list = userService.findUser(user);
       /* Map<String, Object> resultMap = new HashMap<>();*/
        if(list != null && list.size() > 0){
            // 表示系统中有这样的用户
            // 得到用户
            user = list.get(0);
            // 把用户的信息保存到session中
            // 得到session
            HttpSession session = request.getSession();
            // 把用户信息保存到session中,便于以后操作其它功能之前判断用户是否已经登录
            session.setAttribute("user", user);
           /* Map<String, Object> dataMap = new HashMap<>();
            dataMap.put("companyId", "010");
            dataMap.put("companyName", "ujiuye");
            //生成token并存入数据返回
            String token = JwtUtils.createJwt(user.getUid() + "",user.getName(),
                    dataMap);


            resultMap.put("token", token);
            resultMap.put("user", user);
            resultMap.put("msg", "登陆成功");
            return resultMap;*/
            System.out.println("用户存在，正常登录！");
            return user;

        }else {

            throw  new InnertalException("用户不存在");
        }

    }

}
