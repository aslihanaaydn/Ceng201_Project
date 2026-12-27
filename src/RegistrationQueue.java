/** Talepler kuyruğun sonuna eklenir ve başvuru sırasına göre baştan alınır. */
public class RegistrationQueue {
    private Node<RegistrationRequest> front;
    private Node<RegistrationRequest> rear;
    private int count;

    public void enqueue(RegistrationRequest request) {
        Node<RegistrationRequest> node = new Node<>(request);
        // İlk talep hem kuyruğun başı hem de sonu olur.
        if (rear == null) {
            front = node;
        } else {
            rear.next = node;
        }
        rear = node;
        count++;
    }

    // En eski talebi kuyruktan çıkarır. Bekleyen talep yoksa null döndürür.
    public RegistrationRequest dequeue() {
        if (front == null) {
            return null;
        }
        RegistrationRequest request = front.value;
        front = front.next;
        // Son talep çıkınca kuyruğun iki ucu da boş olmalıdır.
        if (front == null) {
            rear = null;
        }
        count--;
        return request;
    }

    // Sayaç sayesinde elemanları tek tek dolaşmadan kuyruk uzunluğunu buluruz.
    public int size() {
        return count;
    }

    // Yazdırırken front yerine geçici bir düğüm kullanarak sırayı koruruz.
    public void printQueue() {
        System.out.println("Waiting (" + count + ") - front first");
        for (Node<RegistrationRequest> p = front; p != null; p = p.next) {
            System.out.println(p.value);
        }
    }
}
