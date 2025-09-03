package arrayaslist;

import java.util.Arrays;
import java.util.List;

public abstract class AdapterStringList
{
    public static void main(){
        // Tenemos un array antiguo, incompatible. El Adaptee.
        String[] array = {"uno", "dos", "tres"};              
        
        // Lo adaptamos a una lista(la interface objetivo) usando Arrays.asList(), El Adapter.
        List<String> lista = Arrays.asList(array);
                
        for (String s : lista) {
            System.out.println(s);
        }
    }    
    
}