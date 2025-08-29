from abc import ABC, abstractmethod


class State(ABC):
    @abstractmethod
    def Insert_card(self):
        pass
    
    @abstractmethod
    def Eject_card(self):
        pass
    
    @abstractmethod
    def Insert_pin(self, pin):
        pass
    
    @abstractmethod
    def sacar_dinero(self, amount):
        pass
    
    
class NoCard(State):
    def Insert_card(self):
        print("Tarjeta insertada")
        return HasCard()
    
    def Eject_card(self):
        print("No hay tarjeta para expulsar")
        return self
    
    def Insert_pin(self, pin):
        print("No hay tarjeta insertada")
        return self
    
    def sacar_dinero(self, amount):
        print("No hay tarjeta insertada")
        return self
    
class HasCard(State):
    def Insert_card(self):
        print("Ya hay una tarjeta insertada")
        return self
    
    def Eject_card(self):
        print("Tarjeta expulsada")
        return NoCard()
    
    def Insert_pin(self, pin):
        if pin == "1234":
            print("PIN correcto")
            return HasPin()
        else:
            print("PIN incorrecto")
            return self
    def sacar_dinero(self, amount):
        print("Primero debe ingresar el PIN")
        return self
    
class HasPin(State):
    def Insert_card(self):
        print("Ya hay una tarjeta insertada")
        return self
    def Eject_card(self):
        print("Tarjeta expulsada")
        return NoCard()
    def Insert_pin(self, pin):
        print("El PIN ya ha sido ingresado")
        return self
    def sacar_dinero(self, amount):
        print(f"Sacando {amount} unidades de dinero")
        return self
    
class ATM:
    def __init__(self):
        self.state = NoCard()
        
    def Insert_card(self):
        self.state = self.state.Insert_card()
        
    def Eject_card(self):
        self.state = self.state.Eject_card()
        
    def Insert_pin(self, pin):
        self.state = self.state.Insert_pin(pin)
        
    def sacar_dinero(self, amount):
        self.state = self.state.sacar_dinero(amount)
    

atm = ATM() 
atm.Insert_card()  
atm.Insert_pin("1234")
atm.sacar_dinero(100)  
atm.Eject_card()  
atm.Eject_card()  
atm.Insert_pin("1234")  
atm.sacar_dinero(50)  