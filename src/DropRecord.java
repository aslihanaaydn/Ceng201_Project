/** Bırakılan dersi, öğrenci numarasını ve işlem zamanını saklar. Zaman, 1 Ocak 1970 UTC’den itibaren geçen milisaniyedir. */
public final class DropRecord {
    public final int studentId;
    public final String courseCode;
    public final long dropTime;

    public DropRecord(int studentId, String courseCode, long dropTime) {
        if (courseCode == null || courseCode.isBlank()) {
            throw new IllegalArgumentException("Course code cannot be empty");
        }
        if (studentId <= 0 || dropTime < 0) {
            throw new IllegalArgumentException("Invalid student ID or time");
        }
        this.studentId = studentId;
        // Türkçe dil ayarında küçük i harfinin İ yerine I olmasını sağlarız.
        this.courseCode = courseCode.strip().replace('i', 'I').toUpperCase();
        this.dropTime = dropTime;
    }

    @Override
    public String toString() {
        return studentId + "  " + courseCode + "  " + dropTime;
    }
}
