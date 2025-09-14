public class JavaBasics{


    public static void main(String[] args){
        Pen p1 = new Pen();
        p1.color="Blue";
        p1.tip=5;

        System.out.println("P1 Color : "+ p1.color + " P1 tip : "+ p1.tip);

        p1.changeColor("Black");
        p1.changeTip(2);

        System.out.println("P1 Color : "+ p1.color + " P1 tip : "+ p1.tip);

        Employe e1 = new Employe();
        e1.name="Ashok";
        e1.id=2024011004;
        e1.salary=10000;
        e1.department="CSE AIML";
        e1.designation="Prompt Engineer";
        e1.age=25;
        e1.leaveBalance=14;


        displayInfo(e1);
        Bankaccount acc1 =  new Bankaccount();
        acc1.username="Ashok_codes";
        acc1.setPassword("ashok123");
        acc1.getPassword();

        System.out.println("Username : " + acc1.username);
        System.out.println("Password : "+ acc1.getPassword());





    }
    public static void displayInfo(Employe e1){
        System.out.println("Employe ID : "+e1.id+" \nName: "+ e1.name+"\nSalary: "+ e1.salary + "\nDepartment "+e1.department+"\nDesignation: "+ e1.designation+ "\nAge: "+ e1.age + "\nBalance of Leaves : "+ e1.leaveBalance + "\nNew Salary "+ e1.increment);
    }

    static class Bankaccount{
        public String username;
        private String password;

        public void setPassword(String newPassword){
            password=newPassword;
        }
        public String getPassword(){
            return this.password;
        }

    }

    static class Pen{
        String color;
        int tip;

        void changeColor(String newColor){
            color=newColor;
        }

        void changeTip(int newTip){
            tip=newTip;
        }
    }

    static class Student{
        String name;
        int age;
        double percentage;
        void calculateMarks(int phy,int chem,int math){
            percentage=(math+phy+chem)/3*100;
        }
    }

    static class Employe{
        String name;
        int id;
        int age;
        String designation;
        double salary;
        String department;
        int leaveBalance;
        double increment;


    }
}