package com.coders.springjdbc;

import com.coders.springjdbc.service.Service;
import com.coders.springjdbc.service.ServiceImp;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

public class MainClass {
    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("com/coders/springjdbc/second/std.xml");
        System.out.println("XML file is uploaded...");

        Service service = context.getBean(ServiceImp.class);
        System.out.println("Hello...");

        Scanner sc = new Scanner(System.in);
        boolean status = true;

        while (status) {
            System.out.println(" Student Details ");
            System.out.println("1. Insert Student Data");
            System.out.println("2. Update Student Details");
            System.out.println("3. Delete Student Details");
            System.out.println("4. select Student by id");
            System.out.println("5. Select All");
            System.out.println("6. Exit from the preogram ");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    service.insertDataIntoStudent();
                    break;
                case 2:
                    service.updateStudnetDetails();
                    break;
                case 3:
                    service.deleteStudentDetails();
                    break;
                case 4:
                   service.selectStudentById();
                   break;
                case 5:
                    service.selectStudentDetails();
                    break;
                case 6:
                	status = false;
                    System.out.println("Exiting From program...");
                    break;
                default:
                    System.out.println("Invalid choice, please try again!");
            }
        }

        sc.close();
    }
}
