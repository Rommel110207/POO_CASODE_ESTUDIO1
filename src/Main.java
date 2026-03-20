import javax.swing.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int presents = 0;
        int aussents = 0;

        JOptionPane.showMessageDialog(null, "***ASISTENCIA***\nIndicación: Escribe 'FIN' en el nombre para terminar los registros ");
        String name = JOptionPane.showInputDialog("Nombre del alumno\n (o escribe 'FIN' para terminar): ");

        while (name != null && !name.equalsIgnoreCase("FIN")) {

            if (name.trim().isEmpty()) {

                JOptionPane.showMessageDialog(null, "EL espacio no puede quedar vacio", "Error", JOptionPane.ERROR_MESSAGE);

            } else {
                String anwser = JOptionPane.showInputDialog("¿" + name + "está presente?\n(P = Presente, A = Ausente)");
                if (anwser == null) {
                    break;

                }
                anwser = anwser.trim().toUpperCase();
                if (anwser.equals("P"))
                {
                    presents++;
                }
                else if (anwser.equals("A"))
                {
                    {
                        aussents++;
                    }



                }
                else
                {
                    JOptionPane.showMessageDialog(null, "Opción no válida. Debes ingresar 'P' o 'A'.", "Error", JOptionPane.ERROR_MESSAGE);

                }
                name = JOptionPane.showInputDialog("Nombre del alumno\n (o escribe 'FIN' para terminar): ");


            }
            int totalStudents = presents + aussents;

            String messageResoomer = "*** Resumen asistencia ***\n"
                    + "Total de estudiantes evaluados" + totalStudents + "\n"
                    + "Número de presentes: " + presents + "\n"
                    + "Número de ausentes: " + aussents + "\n";
            JOptionPane.showMessageDialog(null, messageResoomer, "Resumen Final", JOptionPane.INFORMATION_MESSAGE);


        }


    }
}



