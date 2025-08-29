from abc import ABC, abstractmethod


class ServerVideojuegos(ABC):
    @abstractmethod
    def enviar_mensaje(self, ataque, sender):
        pass


class ServidorConcreto(ServerVideojuegos):
    def __init__(self):
        self.usuarios = []  

    def enviar_mensaje(self, ataque, sender):
        for user in self.usuarios:
            if user != sender:  
                user.recibir_ataque(ataque, sender)


class Usuario:
    def __init__(self, nombre, servidor):
        self.nombre = nombre
        self.servidor = servidor
        servidor.usuarios.append(self)  

    def atacar(self, ataque):
        print(f"{self.nombre} lanza un ataque: {ataque}")
        self.servidor.enviar_mensaje(ataque, self)

    def recibir_ataque(self, ataque, usuario):
        print(f"{self.nombre} recibe notificación: {usuario.nombre} ha usado {ataque}")


server = ServidorConcreto()
jugador1 = Usuario("Jugador1", server)
jugador2 = Usuario("Jugador2", server)
jugador3 = Usuario("Jugador3", server)

jugador1.atacar("Fuego")
jugador2.atacar("Hielo")
jugador3.atacar("Rayo")
