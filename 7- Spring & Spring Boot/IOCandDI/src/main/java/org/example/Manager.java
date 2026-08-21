package org.example;

public class Manager {

    //using xml
//    Employee employee;
//    public void setEmployee(Employee employee){
//        this.employee = employee;
//    }
//    public void callManager(){
//        employee.callEmployee();

    //using config.java
        Employee employee;
    public Manager( Employee employee){
        this.employee = employee;
    }

    public void call(){
       System.out.println("Manager is clalled!");
   }

   public void work(){
       employee.callEmployee();
   }
}
