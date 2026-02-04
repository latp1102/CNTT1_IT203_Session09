public class b5 {
    public static class Employee{
        public double calculateSalary(){
            return 0;
        }
    }
    public static class OfficeEmployee extends Employee{
        private double salary;
        private double bonus;
        public OfficeEmployee(double salary, double bonus){
            this.salary = salary;
            this.bonus = bonus;
        }
        @Override
        public double calculateSalary(){
            return salary + bonus;
        }
    }
    public static class ProductionEmloyee extends Employee{
        private int product;
        private double price;
        public ProductionEmloyee(int product, double price){
            this.product = product;
            this.price = price;
        }
        @Override
        public double calculateSalary(){
            return product * price;
        }
    }
    public static void main(String[] args){
        Employee[] employees = {new OfficeEmployee(20, 10),
        new ProductionEmloyee(200, 100),
        new OfficeEmployee(300, 200)};
        double total = 0;
        for(int i = 0; i < employees.length; i++){
            total += employees[i].calculateSalary();
        }
        System.out.println("Tổng lương: " + total);
    }
}
