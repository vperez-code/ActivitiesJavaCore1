package tasks.task1;

public class Checker {
    private int size;
    private int[] array;
    public Checker(int size, int[] array) {
        if (array == null) throw new IllegalArgumentException("The array cant be null.");
        if (array.length != size) throw new IllegalArgumentException("The array size dosen't match the variable size.");
        this.array=array;
        this.size=size;
    }

    public int getSize() {
        return size;
    }

    public int[] getArray() {
        return array;
    }

    public boolean isSorted(){
        int actNumber,nextNumber;

        for(int i=1; i<getSize();i++){
            actNumber = getArray()[i-1];
            nextNumber = getArray()[i];
            if(actNumber > nextNumber){
                return false;
            }
        }
        return true;
    }
}
