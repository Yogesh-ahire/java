package org.example;

import org.springframework.stereotype.Component;

@Component
public class Student {
    public void callStudent(){
        System.out.println("you called teacher, teacher is calling student");
    }
}
