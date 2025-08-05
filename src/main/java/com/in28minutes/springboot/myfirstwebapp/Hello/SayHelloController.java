package com.in28minutes.springboot.myfirstwebapp.Hello;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller // 웹 요청을 처리하는 컴포넌트
public class SayHelloController {

    @RequestMapping("say-hello") // sayhello URL Mapping

    @ResponseBody // return 하는 문자열이 그대로 보이도록 하는 역할(그렇지 않으면 View를 찾게 됨)
    public String sayHello(){
        return"Hello! What are you learning today?";
    }

    @RequestMapping("say-hello-html") // sayhello URL Mapping

    @ResponseBody // return 하는 문자열이 그대로 보이도록 하는 역할(그렇지 않으면 View를 찾게 됨)
    public String sayHelloHtml(){

        StringBuffer sb = new StringBuffer();
        sb.append("<html>");
        sb.append("<head>");
        sb.append("<title> My first HTML Page </title>");
        sb.append("</head>");
        sb.append("<body>");
        sb.append("My First html page with body - Changed");
        sb.append("</body>");
        sb.append("</html>");

        return sb.toString();
    }


    @RequestMapping("say-hello-jsp") // sayhello URL Mapping
    public String sayHelloJSP(){
        return"SayHello"; //sayHello jsp 파일 이름으로 찾아감
    }
}