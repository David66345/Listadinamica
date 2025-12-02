package Pojo;

public class Paciente {
    //Un Pojo es una clase de Java simple y que no hereda de otras clases
    //Representa datos y pbjetos simples para la transferencia de datos a partir de getters y setters
    //Son utiles para transferir datos entre diferentes capas y Activties de una aplicacion, para poder mostrarlos y acceder a ellos

    String Nombre,Apaterno,Amaterno,Edad,Alergias,Telefono,No_Seguro,Direccion,Colonia;
    //Se le esta diciendo a la ArrayList que tendra esta estructura

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String telefono) {
        Telefono = telefono;
    }

    public String getNo_Seguro() {
        return No_Seguro;
    }

    public void setNo_Seguro(String no_Seguro) {
        No_Seguro = no_Seguro;
    }

    public String getDireccion() {
        return Direccion;
    }

    public void setDireccion(String direccion) {
        Direccion = direccion;
    }

    public String getColonia() {
        return Colonia;
    }

    public void setColonia(String colonia) {
        Colonia = colonia;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getApaterno() {
        return Apaterno;
    }

    public void setApaterno(String apaterno) {
        Apaterno = apaterno;
    }

    public String getAmaterno() {
        return Amaterno;
    }

    public void setAmaterno(String amaterno) {
        Amaterno = amaterno;
    }

    public String getEdad() {
        return Edad;
    }

    public void setEdad(String edad) {
        Edad = edad;
    }

    public String getAlergias() {
        return Alergias;
    }

    public void setAlergias(String alergias) {
        Alergias = alergias;
    }
}
