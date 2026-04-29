public class GradeBookTest {
    public static void main(String[] args) {
        GradeBook book = new GradeBook(3, 2);

        book.setGrade(0, 0, 85);
        book.setGrade(0, 1, 90);
        book.setGrade(1, 0, 70);
        book.setGrade(1, 1, 75);
        book.setGrade(2, 0, 95);
        book.setGrade(2, 1, 88);

        for (int i = 0; i < 3; i++) {
            System.out.println("Student " + (i + 1) + " average: " + book.getAverage(i));
        }
    }
}