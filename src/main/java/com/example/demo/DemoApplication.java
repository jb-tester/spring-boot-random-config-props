package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@ConfigurationPropertiesScan
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

}

@RestController
@RequestMapping("/")
class SomeController {
    private final UseRandomPropertiesAsValue useRandomPropertiesAsValue;
    private final UseRandomPropertiesAsProperties useRandomPropertiesAsProperties;

    SomeController(UseRandomPropertiesAsValue useRandomPropertiesAsValue, UseRandomPropertiesAsProperties useRandomPropertiesAsProperties) {
        this.useRandomPropertiesAsValue = useRandomPropertiesAsValue;
        this.useRandomPropertiesAsProperties = useRandomPropertiesAsProperties;
    }

    @RequestMapping(path = "/asValues", method = RequestMethod.GET)
    public ResponseEntity<String> requestString() {
        return ResponseEntity.ok(useRandomPropertiesAsValue.getProperties());
    }

    @RequestMapping(path = "/asProperties", method = RequestMethod.GET)
    public ResponseEntity<String> requestProperties() {
        return ResponseEntity.ok(useRandomPropertiesAsProperties.getProperties());
    }
}

@Service
class UseRandomPropertiesAsValue {


    @Value("${valsrandom.props.test1}")
    String test1;
    @Value("${valsrandom.props.test2}")
    String test2;
    @Value("${valsrandom.props.test3}")
    String test3;
    @Value("${valsrandom.props.test4}")
    String test4;
    @Value("${valsrandom.props.test5}")
    String test5;

    public String getTest1() {
        return test1;
    }

    public String getTest2() {
        return test2;
    }

    public String getTest3() {
        return test3;
    }

    public String getTest4() {
        return test4;
    }

    public String getTest5() {
        return test5;
    }

    public String getProperties() {
        return "Random properties as @Value annotations:\n"+ getTest1() + "\n" + getTest2() + "\n" + getTest3() + "\n" + getTest4() + "\n" + getTest5() + "\n";
    }
}

@ConfigurationProperties(prefix = "myrandom.props")
class MyProperties {
    String test1;
    String test2;
    String test3;
    String test4;
    String test5;

    public String getTest1() {
        return test1;
    }

    public void setTest1(String test1) {
        this.test1 = test1;
    }

    public String getTest2() {
        return test2;
    }

    public void setTest2(String test2) {
        this.test2 = test2;
    }

    public String getTest3() {
        return test3;
    }

    public void setTest3(String test3) {
        this.test3 = test3;
    }

    public String getTest4() {
        return test4;
    }

    public void setTest4(String test4) {
        this.test4 = test4;
    }

    public String getTest5() {
        return test5;
    }

    public void setTest5(String test5) {
        this.test5 = test5;
    }
}

@Service
class UseRandomPropertiesAsProperties {
    private final MyProperties myProperties;
    public UseRandomPropertiesAsProperties(MyProperties myProperties) {
        this.myProperties = myProperties;
    }
    public String getProperties() {
        String test1 = myProperties.getTest1();
        String test2 = myProperties.getTest2();
        String test3 = myProperties.getTest3();
        String test4 = myProperties.getTest4();
        String test5 = myProperties.getTest5();
        return "Random properties as @ConfigurationProperties class props:\n"+ test1 + "\n" + test2 + "\n" + test3 + "\n" + test4 + "\n" + test5 + "\n";
    }
}