import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MyLL<Integer> myList = new MyLL<>();

//        for(int i = 0; i < 4; i++) {
//            myList.addLast(i);
//        }

        myList.addLast(0);
        myList.addLast(1);
       // myList.addLast(2);
      //  myList.addLast(3);
      //  myList.addLast(4);

        System.out.println(myList.remove(0));


        //System.out.println(myList.set(0,100));

        System.out.println("done");
    }
}