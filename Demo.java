public class Demo {
    public static void main(String[] args) {
        Product p1=new Product(4.0,"FA25-BSE-233","A+",90);
        p1.setCgpa(3.0);
        p1.setId("FA25-BSE-233");
        p1.setGrade("B-");
        p1.setNumber(75);
        System.out.printf("Student Result: CGPA = %.2f", p1.getCgpa());
        System.out.printf(" ID = %s,", p1.getId());
        System.out.printf(" Grade = %s,", p1.getGrade());
        System.out.printf(" Number = %d%n", p1.getNumber());
        System.out.print(p1.displayResult());
    }
}