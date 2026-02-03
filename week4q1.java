class student{
    private int marks=0;
    public void SetMarks(int m){
        marks=m;
    }
    public int getMarks(){
        return marks;
    }
}
public class week4q1{
    public static void main(String[] args){
        student s1=new student();
        s1.SetMarks(90);
        System.out.println("student marks"+s1.getMarks());
    }
}