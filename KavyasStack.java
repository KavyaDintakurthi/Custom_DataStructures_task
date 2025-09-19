package firstday;
import java.util.Scanner;
public class KavyasStack {
    private int top;
    private int[] stackArray;
    private int maxSize;
    public KavyasStack(int n){
        maxSize=n;
        stackArray=new int[maxSize];
        top=-1;
    }
    public void push(int value){
        if(top==maxSize-1)
            System.out.println("Stack overflow");
        else
            stackArray[++top]=value;
    }
    public int pop(){
        if(top==-1) {
            System.out.println("Stack underflow");
            return -1;
        }
        else
            return stackArray[top--];
    }
    public int peek(){
        if(top==-1){
            System.out.println("Stack is Empty");
            return -1;
        }
        else
            return stackArray[top];
    }
    public int search(int n){
        for(int i=0;i<maxSize;i++) {
            if(stackArray[i]==n)
                return i;
        }
        return -1;
    }
    public int size(){
        return top+1;
    }
}