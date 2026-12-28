//Liste, queue ve stack aynı node yapısını kullanır. T, saklanan verinin türü. 
final class Node<T> {
    final T value;
    // Son düğümde next değeri null olur.
    Node<T> next;

    Node(T value) {
        // Boş yapıyı null ile gösterdiğimiz için düğümün kendi verisi null olamaz.
        if (value == null) {
            throw new NullPointerException("Value can't be null");
        }

        this.value = value;
    }
}
