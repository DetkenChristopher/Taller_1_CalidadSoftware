from abc import ABC, abstractmethod

class Bicicleta:
    def pedalear(self):
        print("La bicicleta avanza pedaleando.")

    def detener(self):
        print("La bicicleta se detiene.")


class Auto:
    def acelerar(self):
        print("El auto acelera.")

    def frenar(self):
        print("El auto frena.")


class AdapterVehiculo:
    def __init__(self, vehiculo):
        self.vehiculo = vehiculo

    def acelerar(self):
        if isinstance(self.vehiculo, Auto):
            self.vehiculo.acelerar()
        elif isinstance(self.vehiculo, Bicicleta):
            self.vehiculo.pedalear()
        else:
            raise ValueError("Vehículo no soportado")

    def frenar(self):
        if isinstance(self.vehiculo, Auto):
            self.vehiculo.frenar()
        elif isinstance(self.vehiculo, Bicicleta):
            self.vehiculo.detener()
        else:
            raise ValueError("Vehículo no soportado")



auto = Auto()
bici = Bicicleta()

adapter_auto = AdapterVehiculo(auto)
adapter_bici = AdapterVehiculo(bici)

print("Auto:")
adapter_auto.acelerar()
adapter_auto.frenar()

print("\nBicicleta:")
adapter_bici.acelerar()
adapter_bici.frenar()
