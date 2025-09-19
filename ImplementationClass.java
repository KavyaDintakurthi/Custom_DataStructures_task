package firstday;
import java.util.Arrays;
import static firstday.KavyasArrayList.data;
public class ImplementationClass {
    public static void main(String[] args) {
        KavyasStack s=new KavyasStack(5);
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);
        s.push(60);
        System.out.println(s.pop());
        System.out.println(s.peek());
        System.out.println("ur element is found at index: "+s.search(400));
        System.out.println(s.size());

        KavyasArrayList k=new KavyasArrayList(3);
        k.add(10);
        k.add(20);
        k.add(30);
        k.add(40);
        System.out.println(k.get(2));
        System.out.println(k.get(8));
        k.set(0,100);
        k.addFirst(88);
        System.out.println(Arrays.toString(data));
        k.remove(7);
        k.remove(0);
        System.out.println(Arrays.toString(data));
        k.add(22);
        System.out.println(Arrays.toString(data));
        System.out.println(k.size());
    }
}
