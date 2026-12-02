package cine;
import java.io.IOException;
public class Cine{
  public static void main(String args[]){
      GestorCuentas gestor= new GestorCuentas();
      try{  
        gestor.cargar();
      }
      catch(IOException e){
        System.out.println("Error " + e.getMessage());
          return;
      }
      int opcion;
      do{
        System.out.println("\t--Selecciona una opcion--");
        System.out.println("1.Nuevo registro de cliente");
        System.out.println("2.Ingreso al sistema");
        System.out.println("3.Salir");
        opcion=Entrada.leerEnteroEnRango("Opcion:",1,3);
        switch (opcion){
          case 1:
            System.out.println("punto 4");
            break;
          case 2:
            System.out.println("punto 5");
            break;
        }
      }while(opcion!=3);
  }

}
