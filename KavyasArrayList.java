package firstday;
import java.util.Arrays;
public class KavyasArrayList {
    static int[] data;
    private int size;
    public KavyasArrayList(int n){
        data=new int[n];
        size=0;
    }
    //adding an element at last
    public void add(int value){
        if(size==data.length)
            resize();
        data[size++]=value;
    }
    //retrieving data r getting a value based on index
    public int get(int index){
        if(index<0||index>= data.length)
            return -1;
        else
            return data[index];
    }
    //setting a new value r update
    public int set(int index,int value){
        if(index<0||index>= data.length)
            return -1;
        else
            return data[index]=value;
    }
    //removing an element based on index
    public void remove(int index){
        if(index<0||index>= data.length)
            System.out.println("Index out of bounds");
        else {
            for (int i = index; i < size - 1; i++)
                data[i] = data[i + 1];
            size--;
        }
    }
    private void resize() {
        int[] newData = new int[data.length *2];
        for (int i = 0; i < data.length; i++)
            newData[i] = data[i];
        data = newData;
    }
    public int size(){
        return size;
    }
    public void addFirst(int value) {
        if (size == data.length) {
            resize();
        }
        for (int i = size; i > 0; i--)
            data[i] = data[i - 1];
        data[0] = value;
        size++;
    }
}