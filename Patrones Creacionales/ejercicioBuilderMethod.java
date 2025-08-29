
class Computer {
    private String cpu;
    private String ram;
    private String storage;

    
    private Computer() {}

    
    public String getCpu() {
        return cpu;
    }

    public String getRam() {
        return ram;
    }

    public String getStorage() {
        return storage;
    }

    @Override
    public String toString() {
        return "CPU: " + cpu + ", RAM: " + ram + ", Storage: " + storage;
    }

   
    public static class ComputerBuilder {
        private Computer computer;

        public ComputerBuilder() {
            computer = new Computer();
        }

        public ComputerBuilder setCpu(String cpu) {
            computer.cpu = cpu;
            return this;
        }

        public ComputerBuilder setRam(String ram) {
            computer.ram = ram;
            return this;
        }

        public ComputerBuilder setStorage(String storage) {
            computer.storage = storage;
            return this;
        }

        public Computer build() {
            return computer;
        }
    }
}


public class Main {
    public static void main(String[] args) {
        Computer pc = new Computer.ComputerBuilder()
                .setCpu("Intel i7")
                .setRam("16GB")
                .setStorage("512GB SSD")
                .build();

        System.out.println(pc);
    }
}
