package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.core.env.Environment;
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
    private final UseRandomPropertiesAsValueFirst useRandomPropertiesAsValueFirst;
    private final UseRandomPropertiesAsProperties useRandomPropertiesAsProperties;
    private final UseRandomPropertiesAsValueSecond useRandomPropertiesAsValueSecond;
    private final UseRandomPropertiesAsEnv useRandomPropertiesAsEnv;

    SomeController(UseRandomPropertiesAsValueFirst useRandomPropertiesAsValueFirst, UseRandomPropertiesAsProperties useRandomPropertiesAsProperties, UseRandomPropertiesAsValueSecond useRandomPropertiesAsValueSecond, UseRandomPropertiesAsEnv useRandomPropertiesAsEnv) {
        this.useRandomPropertiesAsValueFirst = useRandomPropertiesAsValueFirst;
        this.useRandomPropertiesAsProperties = useRandomPropertiesAsProperties;
        this.useRandomPropertiesAsValueSecond = useRandomPropertiesAsValueSecond;
        this.useRandomPropertiesAsEnv = useRandomPropertiesAsEnv;
    }

    @RequestMapping(path = "/asValues1", method = RequestMethod.GET)
    public ResponseEntity<String> asValues1() {
        return ResponseEntity.ok(useRandomPropertiesAsValueFirst.getProperties());
    }
    @RequestMapping(path = "/asValues2", method = RequestMethod.GET)
    public ResponseEntity<String> asValues2() {
        return ResponseEntity.ok(useRandomPropertiesAsValueSecond.getProperties());
    }
    @RequestMapping(path = "/asProperties", method = RequestMethod.GET)
    public ResponseEntity<String> requestProperties() {
        return ResponseEntity.ok(useRandomPropertiesAsProperties.getProperties());
    }
    @RequestMapping(path = "/asEvnProperties", method = RequestMethod.GET)
    public ResponseEntity<String> requestEnvProps() {
        return ResponseEntity.ok(useRandomPropertiesAsEnv.getProperties());
    }
}

@Service
class UseRandomPropertiesAsValueFirst {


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
        return "Random properties as @Value annotations: first injection: \n"+ getTest1() + "\n" + getTest2() + "\n" + getTest3() + "\n" + getTest4() + "\n" + getTest5() + "\n";
    }
}
@Service
class UseRandomPropertiesAsValueSecond {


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
        return "Random properties as @Value annotations: second injection:\n"+ getTest1() + "\n" + getTest2() + "\n" + getTest3() + "\n" + getTest4() + "\n" + getTest5() + "\n";
    }
}

@Service
class UseRandomPropertiesAsEnv {

    private final Environment environment;

    UseRandomPropertiesAsEnv(Environment environment) {
        this.environment = environment;
    }
    public String getProperties() {
        String p1 = environment.getProperty("valsrandom.props.test1");
        String p2 = environment.getProperty("valsrandom.props.test1");
        String p3 = environment.getProperty("valsrandom.props.test1");
        return p1 + "\n" + p2 + "\n" + p3 + "\n" ;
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
        String test11 = myProperties.getTest1();
        String test2 = myProperties.getTest2();
        String test3 = myProperties.getTest3();
        String test4 = myProperties.getTest4();
        String test5 = myProperties.getTest5();
        return "Random properties as @ConfigurationProperties class props:\n"+ test1 + "\n" + test11 + "\n" + test2 + "\n" + test3 + "\n" + test4 + "\n" + test5 + "\n";
    }
}