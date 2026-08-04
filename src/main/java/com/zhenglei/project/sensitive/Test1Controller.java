package com.zhenglei.project.sensitive;

import com.zhenglei.project.sensitive.annotation.SensitiveField;
import com.zhenglei.project.sensitive.annotation.SensitiveMethod;
import com.zhenglei.project.sensitive.enums.SensitiveType;
import com.zhenglei.project.sensitive.vo.Response;
import com.zhenglei.project.sensitive.vo.Student;
import com.zhenglei.project.sensitive.vo.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class Test1Controller {

    @SensitiveMethod
    @GetMapping("/testCommon")
    public User testCommon(){
        User user = new User();
        user.setAddress("河南省郑州市二七区幸福小区1号楼1单元101");
        user.setTel("17638572581");
        return user;
    }

    @SensitiveMethod(meta = {
            @SensitiveField(key = "tel", value = SensitiveType.TEL)
    })
    @GetMapping("/testMap")
    public Map<String,Object> testMap(){
        Map<String,Object> map = new HashMap<>();
        map.put("address","河南省郑州市二七区幸福小区1号楼1单元101");
        map.put("tel","17638572583");
        Student s = new Student();
        s.setTel("12345678910");
        map.put("s",s);
        return map;
    }

    @SensitiveMethod
    @GetMapping("/testList")
    public List<User> testList(){
        List<User> list = new ArrayList<>();
        User user = new User();
        user.setAddress("河南省郑州市二七区幸福小区1号楼1单元101");
        user.setTel("17638572581");
        Student s = new Student();
        s.setTel("12345678910");
        user.setStudent(s);
        list.add(user);
        return list;
    }

    @SensitiveMethod
    @GetMapping("/testResponse1")
    public Response testResponse1(){
        Response response = new Response<>();
        User user = new User();
        user.setAddress("河南省郑州市二七区幸福小区1号楼1单元101");
        user.setTel("17638572581");
        Student s = new Student();
        s.setTel("12345678910");
        user.setStudent(s);
        response.setData(user);
        response.setCode("0");
        response.setMessage("success");
        return response;
    }
    @SensitiveMethod
    @GetMapping("/testResponse2")
    public Response testResponse2(){
        Response response = new Response<>();
        List<User> list = new ArrayList<>();
        User user = new User();
        user.setAddress("河南省郑州市二七区幸福小区1号楼1单元101");
        user.setTel("17638572581");
        Student s = new Student();
        s.setTel("12345678910");
        user.setStudent(s);
        list.add(user);
        response.setData(list);
        response.setCode("0");
        response.setMessage("success");
        return response;
    }

    @SensitiveMethod(meta = {
            @SensitiveField(key = "tel", value = SensitiveType.TEL),
            @SensitiveField(key = "address", value = SensitiveType.ADDRESS)
    })
    @GetMapping("/testResponse3")
    public Response testResponse3(){
        Response response = new Response<>();
        Map<String,Object> map = new HashMap<>();
        map.put("address","河南省郑州市二七区幸福小区1号楼1单元101");
        map.put("tel","17638572583");
        Student s = new Student();
        s.setTel("12345678910");
        map.put("s",s);
        response.setData(map);
        response.setCode("0");
        response.setMessage("success");
        return response;
    }
}
