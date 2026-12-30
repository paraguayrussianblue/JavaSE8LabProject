package chapter5.oop.good;

public class InFlexibleCompanyDemo {
    public static void main(String[] args) {
        
        Employee[] employees = new Employee[3];
        employees[0] = new MereClerk("철수", 100);
        employees[1] = new MereClerk("영희", 100);
        employees[2] = new Manager("홍길동", 200);

        for(Employee employee : employees){
            System.out.println(employee.getName() + "의 현재 월급은 " + employee.getSalary() + "만원입니다.");
            employee.manageSalary(10);
            System.out.println(employee.getName() + "의 올린 후의 월급은 " + employee.getSalary() + "만원입니다.");
            System.out.println();
        }
   }
}

