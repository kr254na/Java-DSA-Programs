import java.util.*;
public class removeDuplicate{
    String newstr="";
    public boolean map[] = new boolean[26];

    void traverse(String s, int i) {
        if (i == s.length()) {
            System.out.println(newstr);
            return;
        }
        if (map[s.charAt(i) - 'a'] == true) {
            traverse(s, i + 1);
        }
        else{
            newstr+=s.charAt(i);
            map[s.charAt(i)-'a']=true;
            traverse(s,i+1);
        }
    }
    public static void main(String args[]){
        removeDuplicate ob=new removeDuplicate();
        ob.traverse("shivanshagarwal",0);
    }
}