package pruebas;

import java.util.Map;

public interface Comprobaciones {


    public static boolean esDouble(String a,String b){
      try{

        double oper = Double.parseDouble(a);
        double oper1 = Double.parseDouble(b);
        return true;
      }catch(NumberFormatException e){
        System.out.println("Error");
        return false;

      }
    }

    public static boolean esOperando(String a){
        if(a.equals("+") || a.equals("-") || a.equals("*") || a.equals("/")){
            return true;
        }else{
            return false;
        }
    }

    public static boolean opcionDisponible(String str){
      if(!str.equalsIgnoreCase("upper") && !str.equalsIgnoreCase("lower") && !str.equalsIgnoreCase("reverse") && 
      !str.equalsIgnoreCase("length") && !str.equalsIgnoreCase("trim")){
        System.out.println("Esa opción no existe");
        return false;
        
      }else{
        return true;
      }
    }
    
    
}
