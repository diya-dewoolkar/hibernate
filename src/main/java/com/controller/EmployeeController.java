
package com.controller;

import java.util.Scanner;

import com.entity.Employee;
import com.service.EmployeeService;

public class EmployeeController {

    public static void main(String[] args) {

        EmployeeService es = new EmployeeService();
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert");
        System.out.println("2. Delete");
        System.out.println("3. Update");
        System.out.println("4. Read");

        System.out.println("Enter your choice");
        int choice = sc.nextInt();

        switch (choice) {

        case 1:
            System.out.println("Enter id");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter name");
            String name = sc.nextLine();

            System.out.println("Enter city");
            String city = sc.nextLine();

            System.out.println("Enter exp");
            int exp = sc.nextInt();

            Employee e = new Employee(id, name, city, exp);

            System.out.println(es.insertData(e));
            break;

        case 2:
            System.out.println("Enter id to delete");
            int did = sc.nextInt();

            System.out.println(es.deleteData(did));
            break;

        case 3:
            System.out.println("Enter id to update");
            int uid = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter new name");
            String uname = sc.nextLine();

            System.out.println("Enter new city");
            String ucity = sc.nextLine();

            System.out.println("Enter new exp");
            int uexp = sc.nextInt();

            Employee ue = new Employee(uid, uname, ucity, uexp);

            System.out.println(es.updateData(ue, uid));
            break;

        case 4:
            System.out.println("Enter id to read");
            int rid = sc.nextInt();

            Employee emp = es.getData(rid);

            if (emp != null) {
                System.out.println(emp);
            } else {
                System.out.println("Employee not found");
            }
            break;

        default:
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
