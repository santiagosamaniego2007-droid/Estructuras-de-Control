Algoritmo MenorPrecio
    Definir precio, menor Como Real
    Definir i Como Entero
    Escribir "Ingrese el primer precio:"
    Leer menor
    Para i <- 2 Hasta 5 Hacer
        Escribir "Ingrese otro precio:"
        Leer precio
        Si precio < menor Entonces
            menor <- precio
        FinSi
    FinPara
    Escribir "Menor precio: ", menor
FinAlgoritmo
