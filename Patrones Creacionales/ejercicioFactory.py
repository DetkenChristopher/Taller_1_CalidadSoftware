from abc import ABC, abstractmethod

class presa(ABC):
    @abstractmethod
    def crear_presa(self):
        pass
    
class depredador(ABC):
    @abstractmethod
    def crear_depredador(self):
        pass
    
class Leon(depredador):
    def crear_depredador(self):
        return "León"
    
class Tigre(depredador):
    def crear_depredador(self):
        return "Tigre"
    
class Cebra(presa):
    def crear_presa(self):
        return "Cebra"
    
class Antilope(presa):
    def crear_presa(self):
        return "Antílope"
    
class delfin(depredador):
    def crear_depredador(self):
        return "Delfín"

class pez(presa):
    def crear_presa(self):
        return "Pez"
    

class llanuraFactory:
    def crear_presa(self):
        return Cebra()
    def crear_depredador(self):
        return Leon()
    
class oceanoFactory:
    def crear_presa(self):
        return pez()
    def crear_depredador(self):
        return delfin()
def crear_animales(factory):
    presa = factory.crear_presa()
    depredador = factory.crear_depredador()
    print(f"Depredador: {depredador.crear_depredador()}, Presa: {presa.crear_presa()}")

crear_animales(llanuraFactory())
crear_animales(oceanoFactory())

