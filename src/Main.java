//Dört senaryoyu sırayla çalıştırır. Tek görev için 1 ile 4 arasında bir sayı verilebilir. 
public class Main {
    private static final Student[] DATA = {
            new Student(101, "Zeynep Oktay", "CENG", 2.84, 62),
            new Student(102, "Mina Solak", "MATH", 3.10, 45),
            new Student(103, "Hilal Yelekci", "EE", 3.91, 83),
            new Student(104, "Lidya Pinar", "CENG", 3.18, 51),
            new Student(105, "Sueda Uluca", "IE", 3.62, 77),
            new Student(106, "Esin Bahat", "STAT", 2.71, 33),
            new Student(107, "Aybilge Karaca", "CENG", 3.91, 90),
            new Student(108, "Mete Han", "CHEM", 3.03, 48),
            new Student(109, "Selim Amani", "MATH", 3.64, 96),
            new Student(110, "Abidin Aydin", "CENG", 3.55, 70)
    };
    // COURSES dizisindeki her ders, DATA'daki aynı sıradaki öğrenciye aittir.
    private static final String[] COURSES = {
            "CENG201", "MATH123", "STAT301", "CENG201", "SENG398", "CENG305", "MATH223", "CHEM101"
    };
    // Testleri tekrarladığımızda aynı çıktıyı alabilmek için başlangıç zamanı sabittir.
    private static final long BASE = 1760000000000L;

    private static RegistrationRequest request(int i) {
        return new RegistrationRequest(DATA[i].studentId, COURSES[i], BASE + i * 1000L);
    }

    // Beş öğrenci ekler, 102 numaralı öğrenciyi siler ve 104 numaralı öğrenciyi arar.
    private static void task1() {
        System.out.println("TASK 1 | Student list");
        System.out.println("****************************************************");
        StudentList list = new StudentList();
        for (int i = 0; i < 5; i++) {
            list.addStudent(DATA[i]);
        }
        System.out.println("Added 101 through 105");
        System.out.println("Removed 102: " + list.removeStudent(102));
        System.out.println("Found: " + list.findStudent(104));
        list.printList();
    }

    // Sekiz istekten ilk üçü işlenince sıranın başında 104 numaralı öğrenci kalır. fifo
    private static void task2() {
        System.out.println("TASK 2 | Registration queue");
        System.out.println("****************************************************");
        RegistrationQueue queue = new RegistrationQueue();
        for (int i = 0; i < 8; i++) {
            queue.enqueue(request(i));
        }
        System.out.println("Submitted: " + queue.size());
        for (int i = 0; i < 3; i++) {
            System.out.println("Processed: " + queue.dequeue());
        }
        queue.printQueue();
    }

    // Beş kayıttan son ikisi çıkarılınca tepede ,peek, 103 numaralı öğrencinin kaydı kalır. lifo
    private static void task3() {
        System.out.println("TASK 3 | Drop stack");
        System.out.println("****************************************************");
        DropStack stack = new DropStack();
        for (int i = 0; i < 5; i++) {
            stack.push(new DropRecord(DATA[i].studentId, COURSES[i], BASE + i * 1000L));
        }
        System.out.println("Pushed 5. Latest: " + stack.peek());
        for (int i = 0; i < 2; i++) {
            System.out.println("Popped: " + stack.pop());
        }
        stack.printStack();
    }

    // İstekler işlendikten sonra sistemin durumunu ve sıralanmış listeyi gösterir.
    private static void task4() {
        System.out.println("TASK 4 | University system");
        System.out.println("****************************************************");
        UniversitySystem system = new UniversitySystem();
        for (Student student : DATA) {
            system.addStudent(student);
        }
        for (int i = 0; i < 5; i++) {
            system.addRegistrationRequest(request(i));
        }
        // Bu iki ders, şimdiki kayıt döneminden önce bırakıldı.
        system.addDropRecord(new DropRecord(DATA[5].studentId, COURSES[5], BASE - 2000));
        system.addDropRecord(new DropRecord(DATA[7].studentId, COURSES[7], BASE - 1000));
        for (int i = 0; i < 4; i++) {
            system.processRegistrationRequest();
        }
        system.printState();
        system.sortAndPrintStudents();
    }

    public static void main(String[] args) {
        if (args.length == 0 || args[0].equals("all")) {
            task1();
            task2();
            task3();
            task4();
        } else if (args[0].equals("1")) {
            task1();
        } else if (args[0].equals("2")) {
            task2();
        } else if (args[0].equals("3")) {
            task3();
        } else if (args[0].equals("4")) {
            task4();
        } else {
            System.out.println("Choose 1, 2, 3, 4 or all.");
        }
    }
}
