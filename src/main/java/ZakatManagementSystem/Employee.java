package ZakatManagementSystem;

class Employee {
    int employee_id;
    String employee_name;
    String employee_family_name;
    String employee_ikad;
    String employee_userid;
    String employee_password;
    //int employee_access_level;

    public Employee(int employee_id, String employee_name, String employee_family_name, String employee_ikad, String employee_userid, String employee_password) {
        this.employee_id = employee_id;
        this.employee_name = employee_name;
        this.employee_family_name = employee_family_name;
        this.employee_ikad = employee_ikad;
        this.employee_userid = employee_userid;
        this.employee_password = employee_password;
    }
}
