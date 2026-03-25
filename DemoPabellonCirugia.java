import java.util.ArrayList;
import java.util.Scanner;
public class DemoPabellonCirugia {
    private ArrayList<PabellonCirugia> listaPabellones;

    public DemoPabellonCirugia() {
        listaPabellones = new ArrayList<PabellonCirugia>();
    }

    public void procesa() {
        Scanner teclado = new Scanner(System.in);

        int numero;
        String especialidad;

        for (int i = 0; i < 6; i++) {
            System.out.println("PABELLON " + (i + 1));

            do {
                System.out.print("Ingrese numero del pabellon: ");
                numero = teclado.nextInt();

                if (numero <= 0) {
                    System.out.println("Error: el numero debe ser mayor que 0.");
                }
            } while (numero <= 0);

            teclado.nextLine();

            do {
                System.out.print("Ingrese especialidad: ");
                especialidad = teclado.nextLine();

                if (especialidad.trim().equals("")) {
                    System.out.println("Error: la especialidad no puede estar vacia.");
                }
            } while (especialidad.trim().equals(""));

            PabellonCirugia p = new PabellonCirugia(numero, especialidad);
            listaPabellones.add(p);

            System.out.println();
        }

        for (int i = 0; i < listaPabellones.size(); i++) {
            if (i % 2 == 0) {
                listaPabellones.get(i).setEstado(EstadoPabellon.OCUPADO);
            }
        }

        System.out.println("DATOS DE LOS PABELLONES");
        for (int i = 0; i < listaPabellones.size(); i++) {
            System.out.println("Posicion " + i + ": " + listaPabellones.get(i));
        }

        System.out.println();
        System.out.println("PABELLONES IGUALES");

        boolean hayIguales = false;

        for (int i = 0; i < listaPabellones.size(); i++) {
            for (int j = i + 1; j < listaPabellones.size(); j++) {
                if (listaPabellones.get(i).equals(listaPabellones.get(j))) {
                    System.out.println("Hay pabellones iguales en las posiciones " + i + " y " + j);
                    hayIguales = true;
                }
            }
        }

        if (hayIguales == false) {
            System.out.println("No hay pabellones iguales.");
        }
    }

    public static void main(String[] args) {
        DemoPabellonCirugia demo = new DemoPabellonCirugia();
        demo.procesa();
    }
}