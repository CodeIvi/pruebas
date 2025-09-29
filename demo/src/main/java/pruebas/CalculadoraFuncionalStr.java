package pruebas;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CalculadoraFuncionalStr {
    public static void main(String[] args) {
        String input = "";
        Scanner sc = new Scanner(System.in);

        input = sc.nextLine();
        
        String[] str = input.trim().split(" ");
        
    

     Map <String,OperacionStr> mapaOperacionStr = new HashMap<>();
            mapaOperacionStr.put("upper",a -> a.toUpperCase());
            mapaOperacionStr.put("lower", a->a.toLowerCase());
            mapaOperacionStr.put("reverse", a-> new StringBuilder(a).reverse().toString());
            mapaOperacionStr.put("length", a->String.valueOf(a.length()));
            mapaOperacionStr.put("trim", a->a.trim());

    if(Comprobaciones.opcionDisponible(str[0])){
        OperacionStr oper = mapaOperacionStr.get(str[0]);
        String result = oper.transforma(str[1]);
        System.out.println(result);
    }

    
    

}
    
}

