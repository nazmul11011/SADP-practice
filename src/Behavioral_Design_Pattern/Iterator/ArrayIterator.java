package Behavioral_Design_Pattern.Iterator;

// Concrete Iterator
public class ArrayIterator implements MyIterator {
    private int[] data;
    private int position = 0;

    public ArrayIterator(int[] data){
        this.data = data;
    }

    @Override
    public boolean hasNext() {
        return position < data.length;
    }

    @Override
    public int next() {
        return data[position++];
    }
}
