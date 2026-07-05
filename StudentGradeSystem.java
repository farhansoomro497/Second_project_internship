public class StudentGradeSystem extends Student{
char gradeAssigned;
public StudentGradeSystem(){
    super();
    
    int totalNumber=getTotalNumber();
    int numberOfSubj=getNumberOfSubject();
    int percentage=calculatePercentage(numberOfSubj,totalNumber);
    assignGrade(percentage);
}
public StudentGradeSystem(String Name, String Rollno, String Batch,int grades[]){
    super(Name,Rollno,Batch,grades);

    int totalNumber=getTotalNumber();
    int numberOfSubj=grades.length;
    int percentage=calculatePercentage(numberOfSubj,totalNumber);
    assignGrade(percentage);
}
public int calculatePercentage(int numberOfSubj,int totalNumbersAcheived){
return (totalNumbersAcheived/numberOfSubj)*100;

}
public void assignGrade(int percentage){
    if(percentage>=90){
        gradeAssigned='A';
    }
    else if(percentage>=80 && percentage<90){
        gradeAssigned='B';
    }
    else if(percentage>=70 && percentage<80){
        gradeAssigned='C';
    }
    else if(percentage>=60 && percentage<70){
        gradeAssigned='D';
    }
    else{
        gradeAssigned='F';
    }
}
public void ShowDetailedReport(){
    System.out.println("Student Name: "+getName());
    System.out.println("Student Roll Number: "+getRollNo());
    System.out.println("Total Number of Subjects: "+getNumberOfSubject());
    System.out.println("Total Marks Obtained: "+getTotalNumber());
    System.out.println("Grade Assigned: "+gradeAssigned);
}

public static void main(String[] arg){
    StudentGradeSystem sgs=new StudentGradeSystem();

    sgs.ShowDetailedReport();
}


}