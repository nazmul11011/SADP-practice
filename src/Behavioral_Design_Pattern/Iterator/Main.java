package Behavioral_Design_Pattern.Iterator;

public class Main {
    static void main(String[] args) {
        int[] numbers = {10, 20, 30, 3};
        NumberCollection collection = new NumberCollection(numbers);

        MyIterator iterator = collection.createIterator();

        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
}
