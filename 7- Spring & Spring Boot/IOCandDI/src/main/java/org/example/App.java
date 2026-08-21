package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App
{
    public static void main( String[] args ) {

        //using ApplicationContext.xml
//       ApplicationContext contex = new ClassPathXmlApplicationContext("ApplicationContext.xml");
//       Manager managerobj = (Manager) contex.getBean("mr");
//       managerobj.callManager();

        //using config class with manually creating beans
//        ApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
//        Manager manager = context.getBean(Manager.class);
//        manager.call();
//        Employee employee = context.getBean(Employee.class);
//        employee.call();
//        manager.work();


        // using component and Config.java
//        ApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
//        Teacher teacher = context.getBean(Teacher.class);
//        teacher.callTeacher();

//        ApplicationContext context = new AnnotationConfigApplicationContext("org.example");
//        Teacher teacher = context.getBean(Teacher.class);
//        teacher.callTeacher();

    }
}


