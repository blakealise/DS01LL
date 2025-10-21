import java.lang.reflect.Array;
import java.sql.SQLOutput;

public class MyLL<T> {

    Node<T> head;
    Node<T> tail;

    public void addFirst(T data) {

        Node<T> newNode = new Node(data);

        if(head == null){
            head = newNode;
        }
        else{
            newNode.setNext(head);
            head = newNode;
        }

        // TODO: Implement this method - replace object with generic
        // Hint: Think about pointer manipulation order!
    } //done CHECKED

    public void addLast(T data) {
        // TODO: Implement this method - replace object with generic
        // Hint: Don't forget the empty list edge case!
        Node<T> newNode = new Node(data);

        if(tail == null){ //we kinda know head is null too then
            head = newNode;
            tail = newNode;

        }
        else{
            tail.setNext(newNode);
            tail = newNode;
        }
    } //done CHECKED

    public void add(int index, T data) {
        // TODO: Implement this method - replace object with generic
        // Hint: Be careful with index bounds and pointer order!
        Node<T> newNode = new Node(data);
        Node<T> current = head;
        int count = 0;
        while(current.getNext() != null && count < index-1){
            current = current.getNext();
            count++;
        }
        if(index == 0){
            addFirst(data);
            return;
        }

        if(current.getNext() == null){
          //  current.setNext(newNode);
         //   tail = newNode;
            System.out.println("I cant do that");
        }
        else if(count == size()-1){
              current.setNext(newNode);
              tail = newNode;
        }
        else {
            Node next = current.getNext();
            current.setNext(newNode);
            newNode.setNext(next);
        }
    } //done CHECKED

    public int removeFirst() {
        // TODO: Implement this method
        // Hint: What happens when you remove the only element?
        if(head == null){
            return -1;
        }
        if (head == tail){
            head = null;
            tail = null;
            return 1;
        }
        Node current = head;
        head = current.getNext();
        return 1;
    } //done CHECKED

    public int removeLast() {
        // TODO: Implement this method
        // Hint: What happens when you remove the only element?
        Node<T> current = head;
        if (current == null) {
            return -1;
        }
        else if(current.getNext() == null){
            head = null;
            tail = null;
            return 1;
        }
        else {
            while (current.getNext() != null) {
                if (current.getNext() == tail) {
                    tail = current;
                    current.setNext(null);
                } else {
                    current = current.getNext();
                }
            }
            return 1;
        }
    } //done CHECKED

    public boolean remove(T data) {
        // TODO: Implement this method - replace object with generic
        // Hint: You need the node BEFORE the one you're removing!
        Node<T> current = head;
        if(current == null){
            return false;
        }


        if(current.getNext()==null){
            if (current.getData().equals(data)){
                head = null;
                tail = null;
                return true;
            }
            else return false;
        }
        if(current.getData().equals(data)){
            head = current.getNext();
            return true;
        }





        while(current.getNext() != null && current.getNext() != tail){
            if(head.getData().equals(data)){
            head = head.getNext();
            return true;
            }
            if (current.getNext().getData().equals(data)){

               Node next = current.getNext();
               Node further = next.getNext();
               current.setNext(further);
               return true;
            }

            else{
                current = current.getNext();
            }
        }
        if (current.getNext() == tail && tail.getData().equals(data)){
            System.out.println("asjdfjasdjfsad");
            current.setNext(null);
            tail = current;
            return true;
        }
        return false;
    } //done CHECKED

    public boolean removeFirstOccurrence(T data) {
        // TODO: Implement this method - replace object with generic
        Node<T> current = head;
        if(current == null){
            return false;
        }

        if(current.getNext()==null){
            if (current.getData() == data){
                head = null;
                tail = null;
                return true;
            }
        }

        while(current.getNext() != null && current.getNext() != tail){
            if(head.getData() == data){
                head = head.getNext();
                return true;
            }
            if (current.getNext().getData() == data){

                Node next = current.getNext();
                Node further = next.getNext();
                current.setNext(further);
                return true;
            }

            else{
                current = current.getNext();
            }
        }
        if (current.getNext() == tail && tail.getData() == data){
            System.out.println("asjdfjasdjfsad");
            current.setNext(null);
            tail = current;
        }
        return false;
    } //done CHECKED

    public boolean removeLastOccurrence(T data) {
        // TODO: Implement this method - replace object with generic
        // Hint: Track the previous node of the last occurrence found
        //go through entire thing -
        Node<T> current = head;
        int howManyData = 0;
        int dataX2 = 0;
        //keep count of how many times i run into data
        if (current == null) {
            return false;
        }
        while(current.getNext() != null){
            if(current.getData() == data){
                howManyData++;
            }
            current = current.getNext();
        }
        if(current.getNext()==null && current.getData() == data){
            howManyData++;
        }
        //run thorugh again
        if(howManyData == 0){
            System.out.println("I cant do that!");
        }

        System.out.println(current.getData());
        current = head;

        while(current.getNext() != null && current.getNext()!= tail){
            System.out.println("Num of things found first run: " + howManyData);
            System.out.println("Num of things in second run: " + dataX2);
            if(head.getData() == data){
                dataX2++;
            }

            if(current.getNext().getData() == data){
                dataX2++;
            }

            if(dataX2 == howManyData){
            //    current = current.getNext();
//                System.out.println("ready to remove");
//                System.out.println("I'm at: " + current.getData());
                if(head.getData() == data){
                    current = current.getNext();
                }
                Node removed = current.getNext();

                System.out.println("Current is: " + current.getData());

                System.out.println("Removed is: " + removed.getData());
                if(removed.getNext() != null){
                    System.out.println("Doing the removal");
                    Node point = removed.getNext();
                    current.setNext(point);
                }
                else{
                    System.out.println("I cant do that!!!!!!!!");
                }

            }
            current = current.getNext();
        }


        if (current.getNext() == tail && tail.getData() == data){
            System.out.println("asjdfjasdjfsad");
            current.setNext(null);
            tail = current;
        }
        //when i get data for the nth time, remove

        //make 2 counters (one for orig run though, one for when i hit again)
        return false;
    } //done CHECKED

    public boolean clear() {
        // TODO: Implement this method
        head = null;
        tail = null;
        return true;
    } //done! CHECKED


    public T get(int index) {
        // TODO: Implement this method - replace object with generic
        // Hint: Use a loop counter to traverse the right number of steps
        Node<T> counter = head;
        int count = 0;
        if(head == null){
            return null;
        }
        if(index == 0){
            return head.getData();
        }
        while(counter.getNext() != null){
            System.out.println("count is: " + count);
            if(count == index-1){
                T got = counter.getNext().getData();
                return got;
            }
            counter = counter.getNext();
            count++;
        }
        return null;
    } //done CHECKED

    public T getFirst() {
        // TODO: Implement this method - replace object with generic
        // Hint: Check if list is empty first!
        if(head == null){
            return null;
        }
        return head.getData();
    } //done CHECKED

    public T getLast() {
        // TODO: Implement this method - replace object with generic
        // Hint: Traverse to the end or use tail pointer if available
        if(head == null){
            return null;
        }
        else {
            return tail.getData();
        }
    } //done CHECKED


    public boolean contains(T data) {
        // TODO: Implement this method - replace object with generic
        // Hint: Traverse the entire list checking each node's data
        Node<T> counter = head;

        if(head == null) return false;

        while(counter.getNext() != null){
            if(counter.getData() == data){
                return true;
            }
            counter = counter.getNext();
        }
        if(tail.getData() == data) return true;
        if(head.getData() == data) return true;
        return false;
    } //done CHECKED

    public int indexOf(T data) {
        // TODO: Implement this method - replace object with generic
        // Hint: Keep track of current index while traversing
        // Return -1 if not found
        Node<T> current = head;
        if(head == null) return -1;
        if(tail.getData() == data) return size()-1;
        int count = 0;
        while(current.getNext() != null){
            if(current.getData().equals(data)){
                return count;
            }
            current = current.getNext();
            count++;
        }
        return -1;
    } //done CHECKED

    public int lastIndexOf(T data) {
        // TODO: Implement this method - replace object with generic
        // Hint: Track the last found index during traversal
        int lastIndex = -1;
        if(tail.getData() == data) return size()-1;
        Node<T> current = head;
        int count=0;
        while(current.getNext() != null){
            if (current.getData().equals(data)){
                lastIndex = count;
                count++;
                current = current.getNext();
            }
            else{
                count++;
                current = current.getNext();
            }
        }
        return lastIndex;
    } //done CHECKED

    public T set(int index, T data) {
        // TODO: Implement this method - replace object with generic
        // Hint: Similar to get(), but replace the data
        // Returns old value
        Node<T> current = head;
        int count = 0;
        if(head == null){
            System.out.println("not possible");
            return null;
        }
        if(index == size()-1){
            tail.setData(data);
        }
        while(current.getNext() != null){
            if(count == index){
                Node sat = current;
                sat.setData(data);
                return current.getData();
            }
            current = current.getNext();
            count++;
        }
        return null;
    } //done CHECKED

    public void replaceAll(T oldValue, T newValue) {
        // TODO: Implement this method - replace object with generic
        // Hint: Traverse and replace all instances of old value with new
        Node<T> current = head;
        while(current.getNext() != null){
            if(current.getData().equals(oldValue)){
                Node poo = current;
                poo.setData(newValue);
            }
            current = current.getNext();
        }
        if(current.getNext() == null && current.getData().equals(oldValue)){
            current.setData(newValue);
        }
    } //done CHECKED

    public int size() {
        // TODO: Implement this method
        // Hint: Just return the size field!
        Node<T> current = head;
        int count = 0;
        if (head == null)return 0;
        while(current.getNext() != null){
            count++;
            current = current.getNext();
        }
        return count+1;
        //yay
    } //done CHECKED

    public boolean isEmpty() {
        // TODO: Implement this method
        // Hint: Check if size is 0 or head is null
        if(head == null){
            return true;
        }
        else{
            return false;
        }
    } //done CHECKED

    public void display() {
        // TODO: Implement this method
        // Goal: Print something like "[HEAD] -> 10 -> 20 -> 30 -> [NULL]"
        Node<T> current = head;
        int count = 0;
        if(head == null){
            System.out.println("list is empty");
            return;
        }
        else System.out.print("[HEAD]");
        while(current.getNext() != null){
            count++;
            System.out.print(" -> " + current.getData() );
            current = current.getNext();

        }
        System.out.print( " -> " + tail.getData() + " -> [NULL]");
        System.out.println();
    } //done CHECKED

    public T[] toArray() {
        // TODO: Implement this method - replace object with generic
        // Hint: Create array of size() and populate while traversing
        Node<T> current = head;
        if(head == null)return null;
        T[] help = (T[]) Array.newInstance(current.getData().getClass(),size()-1);
        int count =0;
        while(current.getNext() != null){
            System.out.println("next is not null");
            help[count] = current.getData();
            current = current.getNext();
            count++;
        }
        return help;
    } //done


}
