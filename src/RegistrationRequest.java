// Öğrencinin ders kayıt talebini ve talep zamanını tutar.
public final class RegistrationRequest {
    public final int studentId;
    public final String courseCode;
    public final long requestTime;

    public RegistrationRequest(int studentId, String courseCode, long requestTime) {
        // Ders kodu yoksa isBlank çağrılmadan kontrol sona erer.
        if (courseCode == null || courseCode.isBlank()) {
            throw new IllegalArgumentException("Course code cannot be empty");
        }
        if (studentId <= 0 || requestTime < 0) {
            throw new IllegalArgumentException("Invalid student ID or time");
        }
        this.studentId = studentId;
        // Aynı dersin farklı yazımlarını eşleştirmek için boşlukları temizleyip kodu büyük harfe çeviririz.
        this.courseCode = courseCode.strip().replace('i', 'I').toUpperCase();
        this.requestTime = requestTime;
    }

    @Override
    public String toString() {
        return studentId + "  " + courseCode + "  " + requestTime;
    }
}
