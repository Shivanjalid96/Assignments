package basics;

public class Student {
    int studentId;
    String studentName;
    String studentCity;

    public Student(){
        System.out.println("creating ibject");
    }



        public void study() {
            System.out.println(studentName + " is ");
        }

    public static void main(String[] args) {
        Student st1;
        st1 = new Student();

        st1.studentName="RAM";
        st1.studentId=123;
        st1.studentCity;
    }
}
