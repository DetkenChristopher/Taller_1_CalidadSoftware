
interface Presa {
    String crearPresa();
}

interface Depredador {
    String crearDepredador();
}


class Leon implements Depredador {
    @Override
    public String crearDepredador() {
        return "León";
    }
}

class Tigre implements Depredador {
    @Override
    public String crearDepredador() {
        return "Tigre";
    }
}

class Delfin implements Depredador {
    @Override
    public String crearDepredador() {
        return "Delfín";
    }
}


class Cebra implements Presa {
    @Override
    public String crearPresa() {
        return "Cebra";
    }
}

class Antilope implements Presa {
    @Override
    public String crearPresa() {
        return "Antílope";
    }
}

class Pez implements Presa {
    @Override
    public String crearPresa() {
        return "Pez";
    }
}


interface AnimalFactory {
    Presa crearPresa();
    Depredador crearDepredador();
}


class LlanuraFactory implements AnimalFactory {
    @Override
    public Presa crearPresa() {
        return new Cebra();
    }

    @Override
    public Depredador crearDepredador() {
        return new Leon();
    }
}


class OceanoFactory implements AnimalFactory {
    @Override
    public Presa crearPresa() {
        return new Pez();
    }

    @Override
    public Depredador crearDepredador() {
        return new Delfin();
    }
}


public class Main {
    public static void crearAnimales(AnimalFactory factory) {
        Presa presa = factory.crearPresa();
        Depredador depredador = factory.crearDepredador();
        System.out.println("Depredador: " + depredador.crearDepredador() + 
                           ", Presa: " + presa.crearPresa());
    }

    public static void main(String[] args) {
        crearAnimales(new LlanuraFactory());
        crearAnimales(new OceanoFactory());
    }
}
