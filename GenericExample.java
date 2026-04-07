public class GenericExample {
    public static<T> void Display(T[] a){
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
        }
    }
    public static void main(String[] args) {
        Integer a[]={1,2,3,4,5,6};
        Display(a);
        Float   fa[]={11f,22f,33f,44f,55f};
        Display(fa);
        Character ca[]={'A','B','C','D','E'};
        Display(ca);
    }
}
