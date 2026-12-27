/** Her öğrenci numarasının yalnızca bir kez yer aldığı tek yönlü bağlı liste. */
public class StudentList {
    private Node<Student> head;
    private Node<Student> tail;

    public boolean addStudent(Student s) {
        // Sona ekleme sabit zaman alır. Numara tekrarını kontrol etmek için liste taranır.
        if (findStudent(s.studentId) != null) {
            return false;
        }
        Node<Student> node = new Node<>(s);
        if (tail == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        return true;
    }

    // Baştan başlayarak numarayı arar. Eşleşme yoksa null döndürür.
    public Student findStudent(int id) {
        for (Node<Student> p = head; p != null; p = p.next) {
            if (p.value.studentId == id) {
                return p.value;
            }
        }
        return null;
    }

    // Silinecek düğümü atlamak için bir önceki düğümün bağlantısını değiştiririz.
    public boolean removeStudent(int id) {
        Node<Student> previous = null;
        for (Node<Student> p = head; p != null; p = p.next) {
            if (p.value.studentId == id) {
                // Tek öğrenci silindiğinde hem head hem de tail boş kalır.
                if (previous == null) {
                    head = p.next;
                } else {
                    previous.next = p.next;
                }
                if (p == tail) {
                    tail = previous;
                }
                return true;
            }
            previous = p;
        }
        return false;
    }

    // Öğrencileri listedeki güncel sıralarıyla gösterir.
    public void printList() {
        if (head == null) {
            System.out.println("(empty)");
        } else {
            System.out.println("ID   Name             Dept   GPA   Credits");
        }
        for (Node<Student> p = head; p != null; p = p.next) {
            System.out.println(p.value);
        }
    }

    // Öğrencileri Merge Sort ile en yüksek ortalamadan en düşüğe sıralar.
    public void sortByGpa() {
        head = mergeSort(head);
        // Sıralama son öğrenciyi değiştirebildiği için tail yeniden bulunur.
        tail = head;
        while (tail != null && tail.next != null) {
            tail = tail.next;
        }
    }

    private Node<Student> mergeSort(Node<Student> start) {
        if (start == null || start.next == null) {
            return start;
        }
        // Hızlı gösterici iki adım ilerlerken yavaş olan bir adım ilerler. Böylece orta noktayı buluruz.
        Node<Student> slow = start;
        Node<Student> fast = start.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node<Student> right = slow.next;
        // İki parçayı ayrı ayrı sıralayabilmek için aralarındaki bağlantıyı keseriz.
        slow.next = null;
        return merge(mergeSort(start), mergeSort(right));
    }

    // İki sıralı parçayı mevcut düğümleri kullanarak tek listede birleştirir.
    private Node<Student> merge(Node<Student> a, Node<Student> b) {
        Node<Student> first = null;
        Node<Student> last = null;
        while (a != null && b != null) {
            Node<Student> chosen;
            // Ortalamalar eşitse soldaki öğrenciyi seçerek önceki sırayı koruruz.
            if (a.value.gpa >= b.value.gpa) {
                chosen = a;
                a = a.next;
            } else {
                chosen = b;
                b = b.next;
            }
            if (first == null) {
                first = chosen;
            } else {
                last.next = chosen;
            }
            last = chosen;
        }
        // İki parça da başlangıçta doluydu. Kalan düğümleri son seçilen düğüme bağlarız.
        if (a != null) {
            last.next = a;
        } else {
            last.next = b;
        }
        return first;
    }
}
