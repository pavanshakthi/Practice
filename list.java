import java.util.ArrayList;
import java.util.List;

public class list {
    public static void main(String[] args){
        List<String> list = new ArrayList<>();
        list.add("zidane");
        list.add("messi");
        list.add("ronaldo");
        list.add("yamal");
        System.out.println("List of the students"+ list);

        System.out.println("Access the index elements"+ list.get(2));
        list.remove("messi");
        System.out.println("List of the students"+ list);
    }

}