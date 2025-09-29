package pruebas;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.function.DoubleBinaryOperator;

public class CalculadoraFuncional {

    public static void main(String[] args) {
        String input = "";
        Scanner sc = new Scanner(System.in);

        input = sc.nextLine();
        
        String[] str = input.trim().split(" ");

        Map <String,Operacion> mapasOperaciones = new HashMap<>();

            mapasOperaciones.put("+",(a,b)->a+b);
            mapasOperaciones.put("-",(a,b)->a-b);
            mapasOperaciones.put("*",(a,b)->a*b);
            mapasOperaciones.put("/",(a,b)->a/b);

       
        

        
        while(true){
        if(Comprobaciones.esOperando(str[0]) && Comprobaciones.esDouble(str[1],str[2])){

            double oper1 = Double.parseDouble(str[1]);
            double oper2 = Double.parseDouble(str[2]);

            if(str[0].equals("/") && oper2 == 0){
                System.out.println("No se puede dividir entre 0");
            }else{
            
            Operacion interfaz = mapasOperaciones.get(str[0]);

            double resultado = interfaz.oper(oper1, oper2);

            System.out.println(resultado);
        
        }

            
        }else{
            System.out.println("ERROR");
        }
        input = sc.nextLine();
        str = input.trim().split(" ");
    }
    }
    
    
    
}
  
