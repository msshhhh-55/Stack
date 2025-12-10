import java.util.EmptyStackException;

public class ArrayStack <T>{
    private Object[] a;
    private int size;
    private int initialCapacity;

    public ArrayStack() {
        this(8);
    }

    public ArrayStack(int initialCapacity) {
        this.a = new Object[initialCapacity];
        this.size = 0;
        this.initialCapacity = initialCapacity;
        if(initialCapacity < 1){
            throw new IndexOutOfBoundsException("");
        }
    }
    public void push(T value){
        if(this.size < this.initialCapacity){
            a[this.size++]  = value;}
        else{
            initialCapacity *= 2;
            Object[] a_1 = new Object[initialCapacity];
            for (int i =0 ; i < size; i++){
                a_1[i] = this.a[i];
            }
            this.a = a_1;
        }
    }
    public T pop(){
        if (this.size > 0){
            T popElement = (T) a[this.size - 1];
            a[this.size - 1] = null;
            this.size--;
            return  popElement;
        }
        else{
            throw new EmptyStackException();
        }
    }
    public int size(){
        return this.size;
    }

    public void clear(){
        this.a = new Object[this.initialCapacity];
        this.size = 0;
    }

    public  boolean IsEmpty(){
        return this.size == 0;
    }
    public String toString(){
        if(this.IsEmpty()){return "[]";}
        else{
            String s = new String();
            for(int i = 0; i < this.size; i++){
                s += a[i].toString();
            }
            return s;
        }
    }

    public T peek(){
        if(this.IsEmpty()){
            throw new EmptyStackException();
        }
        else{return (T) this.a[this.size - 1];}
    }

    public boolean ShrinkisNeeded(){
        if((int)(initialCapacity * 0.5) >= this.size){
            return true;
        }
        else{return false;}
    }
}

