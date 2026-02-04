import java.math.BigDecimal;

public class b3 {
    public static class Employee{
        private String name;
        private double salary;
        public Employee(String name, double salary){
            this.name = name;
            this.salary = salary;
        }
        public void display(){
            System.out.println("Tên: " + name);
            System.out.println("Tiền lương: " + salary);
        }
    }
    public static class Manager extends Employee{
        private String room;
        public Manager(String name, double salary, String room){
            super(name, salary);
            this.room = room;
        }
        @Override
        public void display(){
            super.display();
            System.out.print("Phòng ban: " + room);
        }
    }
    public static void main(String[] args) {
        Manager m1 = new Manager("Nguyễn Văn A", 1200000, "dev");
        m1.display();
    }
}
