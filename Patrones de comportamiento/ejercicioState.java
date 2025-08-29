
interface State {
    State insertCard();
    State ejectCard();
    State insertPin(String pin);
    State sacarDinero(int amount);
}


class NoCard implements State {
    @Override
    public State insertCard() {
        System.out.println("Tarjeta insertada");
        return new HasCard();
    }

    @Override
    public State ejectCard() {
        System.out.println("No hay tarjeta para expulsar");
        return this;
    }

    @Override
    public State insertPin(String pin) {
        System.out.println("No hay tarjeta insertada");
        return this;
    }

    @Override
    public State sacarDinero(int amount) {
        System.out.println("No hay tarjeta insertada");
        return this;
    }
}


class HasCard implements State {
    @Override
    public State insertCard() {
        System.out.println("Ya hay una tarjeta insertada");
        return this;
    }

    @Override
    public State ejectCard() {
        System.out.println("Tarjeta expulsada");
        return new NoCard();
    }

    @Override
    public State insertPin(String pin) {
        if ("1234".equals(pin)) {
            System.out.println("PIN correcto");
            return new HasPin();
        } else {
            System.out.println("PIN incorrecto");
            return this;
        }
    }

    @Override
    public State sacarDinero(int amount) {
        System.out.println("Primero debe ingresar el PIN");
        return this;
    }
}


class HasPin implements State {
    @Override
    public State insertCard() {
        System.out.println("Ya hay una tarjeta insertada");
        return this;
    }

    @Override
    public State ejectCard() {
        System.out.println("Tarjeta expulsada");
        return new NoCard();
    }

    @Override
    public State insertPin(String pin) {
        System.out.println("El PIN ya ha sido ingresado");
        return this;
    }

    @Override
    public State sacarDinero(int amount) {
        System.out.println("Sacando " + amount + " unidades de dinero");
        return this;
    }
}


class ATM {
    private State state;

    public ATM() {
        state = new NoCard();
    }

    public void insertCard() {
        state = state.insertCard();
    }

    public void ejectCard() {
        state = state.ejectCard();
    }

    public void insertPin(String pin) {
        state = state.insertPin(pin);
    }

    public void sacarDinero(int amount) {
        state = state.sacarDinero(amount);
    }
}

public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM();

        atm.insertCard();
        atm.insertPin("1234");
        atm.sacarDinero(100);
        atm.ejectCard();
        atm.ejectCard();
        atm.insertPin("1234");
        atm.sacarDinero(50);
    }
}
