
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author Docente
 */
public class Principal {
record Estudiante(String codigo, String nombre, int ciclo, double promedio) { }
enum Nivel { INICIAL, INTERMEDIO, AVANZADO }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        // TODO code application logic here
         List<Estudiante> estudiantes = List.of(
                new Estudiante("2025001", "Ana Torres", 1, 15.8),
                new Estudiante("2025002", "Bruno Díaz", 3, 13.4),
                new Estudiante("2025003", "Carla Mita", 6, 17.1),
                new Estudiante("2025004", "Diego Ríos", 9, 12.0)
        );

        // 3) Generar reporte con text block y clasificación con switch expression
        String reporte = generarReporte(estudiantes);
        System.out.println(reporte);
    }
    static Nivel nivelPorCiclo(int ciclo) {
        return switch (ciclo) {
            case 1, 2 -> Nivel.INICIAL;
            case 3, 4, 5 -> Nivel.INTERMEDIO;
            case 6, 7, 8, 9, 10 -> Nivel.AVANZADO;
            default -> throw new IllegalArgumentException("Ciclo fuera de rango: " + ciclo);
        };
    }
     static String generarReporte(List<Estudiante> lista) {
        StringBuilder sb = new StringBuilder();
        sb.append("""
                ================================
                REGISTRO DE ESTUDIANTES (Java 17)
                Fecha: %s
                ================================
                """.formatted(LocalDate.now()));

        sb.append(String.format("%-9s | %-18s | %-5s | %-11s | %-8s%n",
                "Código", "Nombre", "Ciclo", "Nivel", "Prom"));
        sb.append("----------------------------------------------------------------\n");

        for (Estudiante e : lista) {
            Nivel nivel = nivelPorCiclo(e.ciclo());
            sb.append(String.format("%-9s | %-18s | %-5d | %-11s | %-8.2f%n",
                    e.codigo(), e.nombre(), e.ciclo(), nivel, e.promedio()));
        }

        // Resumen con otra expresión switch (clasificación por promedio)
        long conMerito = lista.stream().filter(e -> switch ((int) Math.round(e.promedio())) {
            case 18, 19, 20 -> true; // sobresaliente
            default -> false;
        }).count();

        sb.append("\nResumen: ").append(conMerito).append(" estudiante(s) con mérito (≥18).\n");
        return sb.toString();
    }
}
