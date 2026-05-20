import models.Persona;

public class BusquedaBinariaPersona {
    
    public static void ordenar(Persona[] personas){
        for (int i = 0; i < personas.length - 1 ; i++ ){

            for (int j = 0; j < personas.length -1 -i; j++){
                
                if (personas[j].getEdad() > personas[j+1].getEdad()){

                    Persona aux = personas [j];
                    personas [j] = personas [j+1];
                    personas[j+1] = aux;
                }
            }
        }
    }

    public static int buscar (Persona[] personas, int objetivo){
    int bajo = 0;
    int alto = personas.length -1 ;

    while ( bajo <= alto ){

        int centro = (bajo + alto) / 2;
        int valorCentro = personas[centro].getEdad();

        for (int i = bajo; i <= alto; i++){
            System.out.print(personas[i].getEdad() + "|");
        }

        System.out.println();

        System.out.print("BAJO= " + bajo + " ALTO= " + alto + " CENTRO= "+ centro + " VALORCENTRO= " + valorCentro);

        if (valorCentro == objetivo){

            System.out.println(" ENCONTRADO");
            return centro;

        }else if(objetivo > valorCentro){
            
            System.out.println(" DERECHA");
            bajo = centro + 1;

        }else if(objetivo < valorCentro){

            System.out.println(" IZQUIERDA");
            alto = centro -1;
        }
    }
    return -1;
}
}


