// Öğrencinin id ve akademik bilgileri nesne oluşturulduktan sonra değişmez. 
public final class Student {
    public final int studentId;
    public final String name;
    public final String department;
    public final double gpa;
    public final int completedCredits;

    public Student(int studentId, String name, String department, double gpa, int completedCredits) {
        // id>0, gpa>0||gpa<4 ve krediler>0.
        if (studentId <= 0 || name == null || name.isBlank()
                || department == null || department.isBlank()
                || !Double.isFinite(gpa) || gpa < 0 || gpa > 4 || completedCredits < 0) {
            throw new IllegalArgumentException("Invalid student data");
        }
        this.studentId = studentId;
        this.name = name.strip();
        this.department = department.strip();
        this.gpa = gpa;
        this.completedCredits = completedCredits;
    }

    @Override
    public String toString() {
        // Ortalamanın her bilgisayarda nokta ve iki ondalık basamakla görünmesini sağlar.-sola yatık
        String grade = String.format("%.2f", gpa).replace(',', '.');
        return String.format("%d  %-16s %-5s  %-4s  %3d",
                studentId, name, department, grade, completedCredits);
    }
}
