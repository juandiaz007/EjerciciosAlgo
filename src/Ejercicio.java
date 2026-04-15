import java.util.ArrayList;
import java.util.List;

public class Ejercicio {
    public static boolean palindromo(String n, int inicio, int fin){

        while(inicio<fin){
            if(n.charAt(inicio) != n.charAt(fin)){
                return false;
            }
            inicio++;
            fin--;
        }
        return true;
    }
    public static void partir(String s, int inicio, List<String> particion, List<String> resultado){
        if (inicio == s.length()){
            resultado.add(String.join("", particion));

        }
    }

}
