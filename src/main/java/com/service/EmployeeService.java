
package com.service;

import com.dao.EmployeeDao;
import com.entity.Employee;

public class EmployeeService {

    EmployeeDao dao = new EmployeeDao();

    // INSERT
    public String insertData(Employee e) {
        return dao.InsertData(e);
    }

    // DELETE
    public String deleteData(int id) {
        return dao.deleteData(id);
    }

    // UPDATE
    public String updateData(Employee e, int id) {
        return dao.updateData(e, id);
    }

    // READ
    public Employee getData(int id) {
        return dao.getData(id);
    }
}
