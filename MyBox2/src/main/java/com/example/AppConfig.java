package com.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    // Bean for default constructor (len=1, wid=1, hig=1)
    @Bean
    public MyBox box1() {
        return new MyBox();
    }

    // Bean for single parameter constructor (len=wid=hig=5)
    @Bean
    public MyBox box2() {
        return new MyBox(5);
    }

    // Bean for three parameter constructor (len=3, wid=4, hig=5)
    @Bean
    public MyBox box3() {
        return new MyBox(3, 4, 5);
    }

    // Bean using setters (len=6, wid=3, hig=4)
    @Bean
    public MyBox box4() {
        MyBox box = new MyBox();
        box.setLen(6);
        box.setWid(3);
        box.setHig(4);
        return box;
    }
}