/** Veri yapılarını ve ders işlemlerini ek test kütüphanesi kullanmadan sınar. */
public class SystemTest {
    private static int checks;

    // Başarısız olan ilk kontrolün numarasını bildirir.
    private static void check(boolean condition) {
        checks++;
        if (!condition) {
            throw new AssertionError("Failed check " + checks);
        }
    }

    // Hem kayıt hem bırakma işlemlerinde eksik ve boş ders kodlarını dener.
    private static void testInvalidCourses() {
        String[] invalidCodes = {null, "", "   "};

        for (String code : invalidCodes) {
            try {
                new RegistrationRequest(1, code, 1000);
                throw new AssertionError("Registration accepted an invalid code");
            } catch (IllegalArgumentException e) {
                check(e.getMessage().equals("Course code cannot be empty"));
            }

            try {
                new DropRecord(1, code, 1000);
                throw new AssertionError("Drop accepted an invalid code");
            } catch (IllegalArgumentException e) {
                check(e.getMessage().equals("Course code cannot be empty"));
            }
        }
    }

    public static void main(String[] args) {
        StudentList list = new StudentList();
        // İlk sıralama boş listede, ikinci sıralama iki öğrenciyle yapılır.
        list.sortByGpa();
        Student a = new Student(1, "Zeynep Oktay", "CENG", 2, 0);
        Student b = new Student(2, "Mina Solak", "MATH", 4, 20);
        check(!list.removeStudent(1) && list.findStudent(1) == null);
        check(list.addStudent(a) && !list.addStudent(a));
        check(list.addStudent(b));
        list.sortByGpa();
        check(list.addStudent(new Student(3, "Hilal Yelekci", "EE", 3, 12)));
        check(list.findStudent(1) == a && list.findStudent(3) != null);
        check(list.removeStudent(3) && list.removeStudent(2) && list.removeStudent(1));
        check(list.addStudent(b) && list.findStudent(2) == b);

        // Aynı zaman damgasına sahip talepler de eklenme sırasıyla çıkmalıdır.
        RegistrationQueue q = new RegistrationQueue();
        RegistrationRequest x = new RegistrationRequest(1, "ceng201", 1);
        RegistrationRequest y = new RegistrationRequest(2, "MATH123", 1);
        check(q.dequeue() == null);
        q.enqueue(x);
        q.enqueue(y);
        check(q.dequeue() == x && q.dequeue() == y && q.size() == 0);
        q.enqueue(y);
        check(q.dequeue() == y);

        // Önce boş yığını, ardından peek işleminin kaydı silmediğini kontrol eder.
        DropStack stack = new DropStack();
        DropRecord drop = new DropRecord(1, "CENG201", 2);
        check(stack.peek() == null && stack.pop() == null);
        stack.push(drop);
        check(stack.peek() == drop && stack.pop() == drop && stack.peek() == null);

        // Aynı derse tekrar kaydolmayı, ders bırakmayı ve geri almayı sınar.
        UniversitySystem u = new UniversitySystem();
        check(!u.addRegistrationRequest(x) && !u.addDropRecord(drop));
        check(u.addStudent(a) && u.addRegistrationRequest(x));
        check(u.processRegistrationRequest() == x && u.isEnrolled(1, "CENG201"));
        check(u.processRegistrationRequest() == null && !u.undoLastDrop());
        u.addRegistrationRequest(x);
        u.processRegistrationRequest();
        check(u.addDropRecord(drop) && !u.isEnrolled(1, "CENG201"));
        check(u.undoLastDrop() && u.isEnrolled(1, "ceng201") && !u.undoLastDrop());
        testInvalidCourses();
        System.out.println("PASS: " + checks + " checks");
    }
}

