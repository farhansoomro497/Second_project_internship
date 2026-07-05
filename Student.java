
import java.util.Scanner;

public class Student{
    private String Name,Rollno,Batch;
    private int numberOfSubjects;
    private int grades[];
    public Student(){
        SetStudentAttributes();
    }
public Student(String Name,String Rollno,String Batch,int grades[]){
    this.Name=Name;
    this.Rollno=Rollno;
    this.Batch=Batch;
    this.numberOfSubjects=grades.length;
    this.grades=new int[grades.length];
    for(int i=0;i<grades.length;i++){
this.grades[i]=grades[i];    
    }

}
public int getNumberOfSubject(){
    return numberOfSubjects;
    
}
public String getName(){
    return Name;
}
public String getRollNo(){
    return Rollno;
}
public int getTotalNumber(){
    int total=0;
    for(int i=0;i<grades.length;i++){
        total+=grades[i];
    }
    return total;
}
public void SetStudentAttributes(){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Student Name");
    Name=sc.nextLine();
    System.out.println("Enter Student Roll Number");
    Rollno=sc.nextLine();   
    System.out.println("Enter No of Subjects");
numberOfSubjects=sc.nextInt();
grades=new int[numberOfSubjects];
for(int i=0;i<numberOfSubjects;i++){
    System.out.println("Enter Marks OF Subject Number "+(i+1));
    grades[i]=sc.nextInt();
}
}


}