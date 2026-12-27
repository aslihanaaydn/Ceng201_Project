/** Öğrenci listesini, bekleyen talepleri, aktif dersleri ve ders bırakma geçmişini yönetir. */
public class UniversitySystem {
    private final StudentList students = new StudentList();
    private final RegistrationQueue queue = new RegistrationQueue();
    private final DropStack drops = new DropStack();
    private Node<String> active;

    public boolean addStudent(Student student) {
        return students.addStudent(student);
    }

    // Listede bulunmayan bir öğrenci için talep oluşturulmaz.
    public boolean addRegistrationRequest(RegistrationRequest request) {
        if (students.findStudent(request.studentId) == null) {
            return false;
        }
        queue.enqueue(request);
        return true;
    }

    // Öğrenci numarası ve ders kodu birlikte bir kaydı tanımlar. Örneğin 101/CENG201.
    public boolean isEnrolled(int id, String code) {
        String key = id + "/" + code.strip().replace('i', 'I').toUpperCase();
        for (Node<String> p = active; p != null; p = p.next) {
            if (p.value.equals(key)) {
                return true;
            }
        }
        return false;
    }

    private void enroll(int id, String code) {
        Node<String> node = new Node<>(id + "/" + code);
        node.next = active;
        active = node;
    }

    // Sıradaki talep kuyruktan çıkar. Aynı ders ikinci kez aktif kayıtlara eklenmez.
    public RegistrationRequest processRegistrationRequest() {
        RegistrationRequest r = queue.dequeue();
        if (r == null) {
            return null;
        }
        if (isEnrolled(r.studentId, r.courseCode)) {
            System.out.println("Already enrolled: " + r);
        } else {
            enroll(r.studentId, r.courseCode);
            System.out.println("Registered: " + r);
        }
        return r;
    }

    // Ders aktifse kaydı siler. Önceki dönemden gelen bırakma kayıtlarını da geçmişe ekler.
    public boolean addDropRecord(DropRecord record) {
        if (students.findStudent(record.studentId) == null) {
            return false;
        }
        String key = record.studentId + "/" + record.courseCode;
        Node<String> previous = null;
        for (Node<String> p = active; p != null; p = p.next) {
            if (p.value.equals(key)) {
                if (previous == null) {
                    active = p.next;
                } else {
                    previous.next = p.next;
                }
                break;
            }
            previous = p;
        }
        drops.push(record);
        return true;
    }

    // Tüm öğrenciler ortak bir yığın kullandığı için sistemdeki son bırakma işlemi geri alınır.
    public boolean undoLastDrop() {
        DropRecord r = drops.peek();
        // Öğrenci derse yeniden kaydolmuşsa geçmişteki kaydı silmeden işlemi durdurur.
        if (r == null || isEnrolled(r.studentId, r.courseCode)) {
            return false;
        }
        enroll(r.studentId, r.courseCode);
        drops.pop();
        return true;
    }

    // Sıralama öncesinde öğrencileri, bekleyen talepleri, bırakılan ve aktif dersleri gösterir.
    public void printState() {
        students.printList();
        queue.printQueue();
        drops.printStack();
        System.out.println("Active enrollments");
        if (active == null) {
            System.out.println("(empty)");
        }
        for (Node<String> p = active; p != null; p = p.next) {
            System.out.println(p.value);
        }
    }

    public void sortAndPrintStudents() {
        students.sortByGpa();
        System.out.println("GPA - descending");
        students.printList();
    }
}
