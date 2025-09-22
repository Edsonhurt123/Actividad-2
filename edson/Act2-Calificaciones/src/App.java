public class App {
    public static void main(String[] args) {
        // Ejemplo de calificaciones
        int[] notas = {85, 90, 78, 92, 88};

        // Crear objeto Alumno
        Alumnos alumno1 = new Alumnos("Edson", notas);

        // Ejecutar el flujo completo
        alumno1.ejecutar();
    }
}
