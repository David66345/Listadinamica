package Global;

import java.util.ArrayList;

import Pojo.Paciente;

public class informacion {
    //En ese arreglo se va a ir agregando al final
    public static final ArrayList<Paciente>Lista_paciente = new ArrayList<>();
    //Lista_paciente se utiliza para almacenar y acceder a la información de los pacientes en la aplicación, desde cualquier clase que tenga acceso a la clase informacion
    //Almacena objetos de tipo paciente en una lista dinamica
    //static: indica que esta variable es compartida por todas las instancias de la clase y se puede acceder a ella directamente a través del nombre de la clase
    //y el final hace que se manden al final del arreglo dinamico

    public static final ArrayList<Paciente>Lista_eliminar=new ArrayList<>();
    //Lista a donde se mandaran los registros eliminados
}
