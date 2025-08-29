class tipoArbol:
    def __init__(self, especie, color, textura):
        self.especie = especie
        self.color = color
        self.textura = textura
    
    def mostrar_atributos(self, x, y):
        print(f"Árbol: {self.especie}, Color: {self.color}, Textura: {self.textura}, Posición: ({x}, {y})")
        

class FabricaArboles:
    tipos = {}  
    
    @classmethod
    def get_tipo_arbol(cls, especie, color, textura):
        key = (especie, color, textura)
        if key not in cls.tipos:
            cls.tipos[key] = tipoArbol(especie, color, textura)
        return cls.tipos[key]
    
class Arbol:
    def __init__(self, x, y, especie, color, textura):
        self.x = x
        self.y = y
        self.tipo = FabricaArboles.get_tipo_arbol(especie, color, textura)
    
tipoArbol1 = Arbol(10, 20, "Roble", "Verde", "Rugosa")
tipoArbol2 = Arbol(15, 25, "Pino", "Verde Oscuro", "Aserrada")
tipoArbol3 = Arbol(10, 20, "Roble", "Verde", "Rugosa")

tipoArbol1.tipo.mostrar_atributos(tipoArbol1.x, tipoArbol1.y)
tipoArbol2.tipo.mostrar_atributos(tipoArbol2.x, tipoArbol2.y)
tipoArbol3.tipo.mostrar_atributos(tipoArbol3.x, tipoArbol3.y)