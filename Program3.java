import java.util.ArrayList;
import java.util.List;

class NameList{
    String name="";
    public int count=0;
    public int getCount(){
        return count;
    }
    public void addName(String name ,List<String> nl){
        synchronized(this){
            this.name=name;
            count++;
        }
        nl.add(name);
    }
}
public class Program3 {
    public static void main(String[] args) {
        NameList nm1=new NameList();
        NameList nm2=new NameList();
        List<String> list=new ArrayList<>();
        nm1.addName("Sugandhi",list);
        nm2.addName("Vishal", list);
        System.out.println(nm1.name+" "+nm1.getCount());
        System.out.println(nm2.name+" "+nm2.getCount());

    }
}
