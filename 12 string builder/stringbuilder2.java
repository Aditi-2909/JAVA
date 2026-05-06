public class stringbuilder2 {
    public static void main(String[] args) {
         StringBuilder sb = new StringBuilder("aditi");
        
        sb.insert(0,'s');
        System.out.println(sb);

        sb.delete(2,3);
        System.out.println(sb);
    }
    
}
