public class Product {
    private double cgpa;
    private String id;
    private String grade;
    private int number;
    public Product(double cgpa, String id, String grade, int number) {
        this.cgpa = cgpa;
        this.id = id;
        this.grade = grade;
        this.number = number;
    }
    void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }
    void setId(String id) {
        this.id=id;
    }
    void setGrade(String grade) {
        this.grade=grade;
    }
    void setNumber(int number) {
        this.number=number;
    }
    double getCgpa(){
        return cgpa;
    }
    String getId() {
        return id;
    }
    String getGrade() {
        return grade;
    }
    int getNumber() {
        return number;
    }
    String displayResult(){
        return String.format("Student Result:  "+" "+"%5.2f , %s , %s ,%d ",cgpa,id,grade,number); 
    }



}
