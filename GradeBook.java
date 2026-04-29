public class GradeBook {
    private int[][] grades;

    public GradeBook(int numStudents, int numExams) {
        grades = new int[numStudents][numExams];
        for (int i = 0; i < numStudents; i++) {
            for (int j = 0; j < numExams; j++) {
                grades[i][j] = -1;
            }
        }
    }

    public void setGrade(int student, int exam, int grade) {
        grades[student][exam] = grade;
    }

    public double getAverage(int student) {
        int total = 0;
        int count = 0;
        for (int j = 0; j < grades[student].length; j++) {
            if (grades[student][j] != -1) {
                total += grades[student][j];
                count++;
            }
        }
        return count == 0 ? 0 : (double) total / count;
    }
}