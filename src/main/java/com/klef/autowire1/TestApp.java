package com.klef.autowire1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestApp 
{
    public static void main(String[] args) 
    {
        ApplicationContext context =
        new ClassPathXmlApplicationContext("spring.xml");

        Student s = context.getBean(Student.class);

        s.display();
    }
}