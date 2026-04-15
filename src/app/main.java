package app;

import picanto.Picanto;
import types.*;
import decorators.*;

public class main {
    public static void main(String[] args) {
        System.out.println("=== KIA Picanto Configurator ===\n");

        Picanto picanto1 = new VibrantMT();
        System.out.println("Vibrant MT Base: $" + formatPrice(picanto1.cost()));

        Picanto picanto2 = new ZenithMT();
        picanto2 = new ThreePieceMat(picanto2);
        picanto2 = new SafelyBolts(picanto2);
        System.out.println("Zenith MT + Tapete 3 piezas + Pernos seguridad: $" + formatPrice(picanto2.cost())); // con un metodo abstracto para la descripcion es la opcion mas adecuada

        Picanto picanto3 = new ZenithAT();
        picanto3 = new Mesh(picanto3);
        picanto3 = new MatrixAlarmGeneral2Controllers(picanto3);
        System.out.println("Zenith AT + Malla + Alarma Matrix 2 controles: $" + formatPrice(picanto3.cost()));

        Picanto picanto4 = new GTLine();
        picanto4 = new PowerButtonAndAlarm(picanto4);
        picanto4 = new ThreePieceMat(picanto4);
        picanto4 = new SafelyBolts(picanto4);
        picanto4 = new MatrixAlarmGeneral2Controllers(picanto4);
        System.out.println("GT Line Full (boton + alarma + tapete + pernos): $" + formatPrice(picanto4.cost()));
    }

    private static String formatPrice(double price) {
        return String.format("%.0f", price).replace(",", ".");
    } //formato para el precio
}
