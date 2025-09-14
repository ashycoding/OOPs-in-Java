
    import java.util.*;
    public class Solution{

        public static void main(String[] args){
            //Scanner sc = new Scanner(System.in);

            Employee e1= new Employee();
            Employee e2= new Employee("Ashok", 1234);
            Employee e= new Employee(e2);

            System.out.println(e2.name + "\n"+ e2.id);
            e.id=234;
            System.out.println(e.name + "\n"+ e.id);


        }

       /* static class Student{
            String name;
            int roll;

            Student(){
                System.out.println("Constructor is Called");
            }

            Student(String name){
                this.name=name;
            }

            Student(int roll){
                this.roll=roll;
            }
        }*/

        static class Employee{
            String name;
            int id;

            Employee(){
                System.out.println("Non Parametric Constructor");
            }

            Employee(String name, int id){
                this.name=name;
                this.id=id;
            }

            Employee(Employee e){
                this.name=e.name;
                this.id=e.id;
            }
        }
    }
