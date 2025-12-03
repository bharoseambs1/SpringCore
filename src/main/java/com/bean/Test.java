package com.bean;

import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class Test {
    public static void main(String[] args) {

        Resource resource = new ClassPathResource("beans.xml");

        XmlBeanFactory factory = new XmlBeanFactory(resource); //xmlbeanfactory is deprecated

        /*Creating objects (beans)
        Injecting dependencies
        Managing bean lifecycle
        Managing bean scopes
        Handling configuration metadata (XML, annotations, Java config)*/

        /*Student student = (Student) factory.getBean("stud1");
        student.display();

        Employee employee = (Employee) factory.getBean("emp1");
        System.out.println(employee);*/

        Employee employee = (Employee) factory.getBean("empSatish");
        System.out.println(employee);
    }
}