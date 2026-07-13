package Behavioral_Design_Pattern.Iterator;

// Concrete Aggregate
public class NumberCollection implements Container {
    private int[] numbers;

    public NumberCollection(int[] numbers){
        this.numbers = numbers;
    }

    @Override
    public MyIterator createIterator() {
        return new ArrayIterator(numbers);
    }
}
