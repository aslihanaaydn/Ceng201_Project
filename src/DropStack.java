/** En son bırakılan dersin kaydı yığının tepesinde tutulur. */
public class DropStack {
    private Node<DropRecord> top;

    public void push(DropRecord record) {
        Node<DropRecord> node = new Node<>(record);
        // Eski tepeyi yeni düğüme bağlayarak önceki kayıtları koruruz.
        node.next = top;
        top = node;
    }

    // En üstteki kaydı silmeden gösterir. Yığın boşsa null döndürür.
    public DropRecord peek() {
        if (top == null) {
            return null;
        } else {
            return top.value;
        }
    }

    // Tepeyi bir sonraki düğüme kaydırır ve çıkardığı kaydı döndürür.
    public DropRecord pop() {
        DropRecord record = peek();
        if (top != null) {
            top = top.next;
        }
        return record;
    }

    // Kayıtları en yeniden en eskiye doğru yazdırır.
    public void printStack() {
        System.out.println("Drops - newest first");
        if (top == null) {
            System.out.println("(empty)");
        }
        for (Node<DropRecord> p = top; p != null; p = p.next) {
            System.out.println(p.value);
        }
    }
}
