import java.util.Arrays;
import java.util.Objects;

public class SimpleHashMap<K,V> {
    transient Node<K,V>[] table;
    int size;
    int threshold;
    float loadFactor;

    public SimpleHashMap() {
        this.table = new Node[16];
        this.threshold = 12;
        this.loadFactor = 0.75f;
    }

     static int hash(Object key){
        int h;
        return (key == null) ? 0 : (h = key.hashCode()) ^ (h >>> 16);
    }
    static class Node<K,V> {
        int hash;
        final K key;
        V value;
        Node<K,V> next;

        public Node(K key, int hash, V value, Node<K, V> next) {
            this.key = key;
            this.hash = hash;
            this.value = value;
            this.next = next;
        }

        public final K getKey() {
            return key;
        }

        public final V getValue() {
            return value;
        }

        public final V setValue(V newValue) {
            V oldValue = value;
            value = newValue;
            return oldValue;

        }

        @Override
        public String toString() {
            return key + "=" +value;
        }

    }
    public V put(K key, V value){
        Node<K,V>[] tableRef = table;
        int hash = hash(key);
        int capacity = tableRef.length;
        int index = (capacity -1) & hash;

        Node<K,V> bucketHead = tableRef[index];
        if (bucketHead == null){
            tableRef[index] = new Node<>(key,hash,value,null);
            size++;
            if (size >= threshold){
                resize();
            }
            return null;
        }
        Node<K,V> currentNode = bucketHead;
        while (currentNode != null){
            K existingKey = currentNode.key;
            if (currentNode.hash == hash &&
                    (Objects.equals(key, existingKey))){
                V oldValue = currentNode.value;
                currentNode.value = value;
                return oldValue;
            }
            if (currentNode.next == null){
                break;
            }
            currentNode = currentNode.next;
        }
        currentNode.next = new Node<>(key,hash,value,null);
        size++;
        if (size >= threshold){
            resize();
        }
        return null;
    }

    public V get(Object key){
        Node<K,V>[] tab;
        Node<K,V> bucketHead;
        int hash;
        int index;

        if ((tab = table) != null){
            hash = hash(key);
            index = (tab.length - 1) & hash;
         if((bucketHead = tab[index]) != null) {
             if (bucketHead.hash == hash && (Objects.equals(key, bucketHead.key))) {
                return bucketHead.value;
             }

             Node<K,V> currentNode = bucketHead.next;
             while (currentNode != null){
                 if (currentNode.hash == hash && (Objects.equals(key, currentNode.key))){
                     return currentNode.value;
                 }
                 currentNode = currentNode.next;
             }
         }

        }
        return null;
    }

    public V remove(Object key){
        Node<K,V>[] tab;
        Node<K,V> bucketHead;
        int hash;
        int index;
        if ((tab = table) != null &&
                (bucketHead = tab[index = (tab.length - 1) & (hash = hash(key))]) != null){
            Node<K,V> currentNode = bucketHead;
            Node<K,V> prevNode = null;

            do {
                K currentKey = currentNode.key;
                if (currentNode.hash == hash && (Objects.equals(key, currentNode.key))){
                    V oldValue = currentNode.value;
                    if (prevNode == null){
                        tab[index] = currentNode.next;
                    } else {
                        prevNode.next = currentNode.next;
                    }
                    size--;
                    return oldValue;
                }
                prevNode = currentNode;
                currentNode = currentNode.next;
            } while (currentNode != null);
        }
        return null;
    }

    public boolean containsKey(Object key){
        return get(key) != null;
    }

    public void clear(){
        Node<K,V>[] tab;
        if ((tab = table) != null && size > 0){
            size = 0;
            for (int i = 0; i < tab.length; i++) {
                tab[i] = null;
            }
        }
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public int size(){
        return size;
    }

    private void resize() {
        Node<K,V>[] oldTable = table;
        int oldCapacity = oldTable.length;
        int newCapacity = oldCapacity << 1;

        Node<K,V>[] newTable = new Node[newCapacity];
        this.table = newTable;

        this.threshold = (int) (newCapacity * loadFactor);

        for (int i = 0; i < oldCapacity; i++) {
            Node<K,V> bucketHead = oldTable[i];
            if (bucketHead != null){
                oldTable[i] = null;
                if (bucketHead.next == null){
                    int newIndex = (newCapacity - 1) & bucketHead.hash;
                    newTable[newIndex] = bucketHead;
                } else {
                    Node<K,V> loHead = null, loTail = null;
                    Node<K,V> hiHead = null, hiTail = null;
                    Node<K,V> current = bucketHead;
                    while (current != null){
                        int newHash = current.hash;
                        if((newHash & oldCapacity) == 0){
                            if (loTail == null){
                                loHead = loTail = current;
                            } else {
                                loTail = loTail.next = current;
                            }
                        } else {
                            if (hiTail == null){
                                hiHead = hiTail = current;
                            } else {
                                hiTail = hiTail.next = current;
                            }

                        }
                        current = current.next;
                    }
                    if (loTail != null){
                        loTail .next=null ;
                        newTable[i]=loHead;
                    }
                    if(hiTail != null){
                        hiTail.next = null;
                        newTable[i + oldCapacity] = hiHead ;
                    }
                }
            }
        }
    }

    @Override
    public String toString() {
        return "SimpleHashMap{" +
                "table=" + Arrays.toString(table) +
                '}';
    }
}
