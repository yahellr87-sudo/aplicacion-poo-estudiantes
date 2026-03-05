
/*
Aplicación simple: Gestión de Estudiantes
Demuestra Programación Orientada a Objetos en Java
Conceptos aplicados:
- Clases
- Atributos
- Constructores
- Métodos
- Instanciación de objetos
*/

// Clase Estudiante
class Estudiante {

    // Atributos de la clase
    String nombre;
    int edad;
    String carrera;

    // Constructor
    public Estudiante(String nombre, int edad, String carrera) {
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
    }

    // Método para mostrar información del estudiante
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
        System.out.println("---------------------------");
    }

    // Método para actualizar la carrera
    public void cambiarCarrera(String nuevaCarrera) {
        carrera = nuevaCarrera;
    }
}

// Clase principal
public class Main {
    public static void main(String[] args) {

        // Instanciación de objetos
        Estudiante estudiante1 = new Estudiante("Ana Lopez", 20, "Ingeniería en Software");
        Estudiante estudiante2 = new Estudiante("Carlos Perez", 22, "Ingeniería en Sistemas");

        // Uso de métodos
        estudiante1.mostrarInformacion();
        estudiante2.mostrarInformacion();

        // Cambio de carrera usando método
        estudiante1.cambiarCarrera("Ingeniería en Desarrollo de Software");

        System.out.println("Después de cambiar carrera:");
        estudiante1.mostrarInformacion();
    }
}
