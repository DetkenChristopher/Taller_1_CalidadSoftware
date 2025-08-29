
class Bicicleta {
    public void pedalear() {
        System.out.println("La bicicleta avanza pedaleando.");
    }

    public void detener() {
        System.out.println("La bicicleta se detiene.");
    }
}


class Auto {
    public void acelerar() {
        System.out.println("El auto acelera.");
    }

    public void frenar() {
        System.out.println("El auto frena.");
    }
}


interface Vehiculo {
    void acelerar();
    void frenar();
}


class AdapterVehiculo implements Vehiculo {
    private Object vehiculo;

    public AdapterVehiculo(Object vehiculo) {
        this.vehiculo = vehiculo;
    }

    @Override
    public void acelerar() {
        if (vehiculo instanceof Auto) {
            ((Auto) vehiculo).acelerar();
        } else if (vehiculo instanceof Bicicleta) {
            ((Bicicleta) vehiculo).pedalear();
        } else {
            throw new IllegalArgumentException("Vehículo no soportado");
        }
    }

    @Override
    public void frenar() {
        if (vehiculo instanceof Auto) {
            ((Auto) vehiculo).frenar();
        } else if (vehiculo instanceof Bicicleta) {
            ((Bicicleta) vehiculo).detener();
        } else {
            throw new IllegalArgumentException("Vehículo no soportado");
        }
    }
}


public class Main {
    public static void main(String[] args) {
        Auto auto = new Auto();
        Bicicleta bici = new Bicicleta();

        Vehiculo adapterAuto = new AdapterVehiculo(auto);
        Vehiculo adapterBici = new AdapterVehiculo(bici);

        System.out.println("Auto:");
        adapterAuto.acelerar();
        adapterAuto.frenar();

        System.out.println("\nBicicleta:");
        adapterBici.acelerar();
        adapterBici.frenar();
    }
}
