import java.util.Scanner;

class gradePointone {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Student Name: ");
        String name = input.next();

        for(int sub = 1; sub <= 6; sub++){
                System.out.print("COURSE: " + sub + "\nMarks: ");
                int marks = input.nextInt();
                if(marks > 0) {
                    if(marks >= 50 && marks <= 52) {
                        System.out.println("Grade: D\nGrade point: 1.0");
                        System.out.println("---------------------------");

                    } else if(marks >= 53 && marks <= 56) {
                        System.out.println("Grade: D+\nGrade point: 1.4");
                        System.out.println("--------------------------");

                    } else if(marks >= 57 && marks <= 60) {
                        System.out.println("Grade: C-\nGrade point: 1.8");
                        System.out.println("---------------------------");

                    } else if(marks >= 61 && marks <= 63) {
                        System.out.println("Grade: C\nGrade point: 2.0");
                        System.out.println("---------------------------");

                    } else if(marks >= 64 && marks <= 67) {
                        System.out.println("Grade: C+\nGrade point: 2.4");
                        System.out.println("---------------------------");

                    } else if(marks >= 68 && marks <= 70) {
                        System.out.println("Grade: B-\nGrade point: 2.8");
                        System.out.println("---------------------------");

                    } else if(marks >= 71 && marks <= 74) {
                        System.out.println("Grade: B\nGrade point: 3.0");
                        System.out.println("---------------------------");

                    } else if(marks >= 75 && marks <= 79) {
                        System.out.println("Grade: B+\nGrade point: 3.4");
                        System.out.println("---------------------------");

                    }  else if(marks >= 80 && marks <= 84) {
                        System.out.println("Grade: A-\nGrade point: 3.8");
                        System.out.println("---------------------------");

                    } else if(marks >= 85 && marks <= 89) {
                        System.out.println("Grade: A\nGrade point: 4.0");
                        System.out.println("---------------------------");

                    } else if(marks >= 90 && marks <= 100) {
                        System.out.println("Grade: A+\nGrade point: 4.0");
                        System.out.println("---------------------------");

                    } else{
                        System.out.println("Failed\nGrade Point: 0.0");
                        System.out.println("--------------------------");
                    }
                }
            
        }
    }  
}