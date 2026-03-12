package com.zbw.controller;

import com.zbw.utils.VerifyCodeUtil;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@Controller
public class VerifyCodeController {

    @RequestMapping("/getVerifyCode")
    @ResponseBody
    public Map<String, String> getVerifyCode(HttpServletRequest request) {
        VerifyCodeUtil.VerifyCode verifyCode = VerifyCodeUtil.generateVerifyCode();

        request.getSession().setAttribute("verifyCode", verifyCode.getCode());

        Map<String, String> result = new HashMap<>();
        result.put("image", verifyCode.getBase64Image());
        return result;
    }
}
