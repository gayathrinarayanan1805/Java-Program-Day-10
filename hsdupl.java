import java.util.HashSet;
public class hsdupl{
public static void main(String[] args){
int[] num = {10, 20, 30, 40, 20, 50, 60, 30, 70, 10};
HashSet<Integer> uniqueItems = new HashSet<>();
HashSet<Integer> duplicates = new HashSet<>();
for (int n : num) {
if (!uniqueItems.add(n)) {
duplicates.add(n);
}
}
System.out.println("\n\nDuplicate values found: " + duplicates);
}
}
