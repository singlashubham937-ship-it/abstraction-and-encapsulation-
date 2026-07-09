//---------------------ENCAPSULATION----------------------//

public class student_managment_system {
    static class student{
        private int roll_number;
        private String name;
        private double marks;
        student(int roll_number,String name,double marks){
            this.roll_number=roll_number;
            this.name=name;
            this.marks=marks;
        }
        int getRoll_number(){
            return roll_number;
        }
        String getName(){
            return name;
        }
        double getMarks(){
            return marks;
        }
        void setName(String name){
            this.name=name;
        }
        void setMarks(double marks){
            if(marks>=0 && marks<=100){
                this.marks=marks;
            }
            else{
                System.out.println("Invalid method");
            }
        }
        void display(){
            System.out.println("Roll Number :"+roll_number);
            System.out.println("NAME :"+name);
            System.out.println("Marks :"+marks);
        }
    }

    public static void main(String[] args){
    student s1=new student(101,"shubham",89.8);
        s1.setMarks(95);

        s1.setMarks(-20);

        s1.setName("Rahul");

        s1.display();
    }
}
