package com.klef.autowire1;

import org.springframework.stereotype.Component;

@Component
public class Certification 
{
    private int id;
    private String name;
    private String dateOfCompletion;

    public Certification() 
    {
        id = 101;
        name = "Java Certification";
        dateOfCompletion = "2025";
    }

    public String toString()
    {
        return id + " " + name + " " + dateOfCompletion;
    }
}