Algoritmo MayorSueldo
    Definir sueldo, mayor Como Real
    Definir i Como Entero
    Escribir "Ingrese el primer sueldo:"
    Leer mayor
    Para i <- 2 Hasta 5 Hacer
        Escribir "Ingrese otro sueldo:"
        Leer sueldo
        Si sueldo > mayor Entonces
            mayor <- sueldo
        FinSi
    FinPara
    Escribir "Mayor sueldo: ", mayor
FinAlgoritmo
