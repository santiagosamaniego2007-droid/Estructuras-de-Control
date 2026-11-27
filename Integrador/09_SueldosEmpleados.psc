Algoritmo SueldosEmpleados
    Definir cantidad, i Como Entero
    Definir sueldo, mayor, menor, suma Como Real
    Repetir
        Escribir "Cantidad de empleados:"
        Leer cantidad
    Hasta Que cantidad > 0
    suma <- 0
    Para i <- 1 Hasta cantidad Hacer
        Repetir
            Escribir "Sueldo del empleado ", i, ":"
            Leer sueldo
        Hasta Que sueldo >= 0
        Si i = 1 Entonces
            mayor <- sueldo
            menor <- sueldo
        SiNo
            Si sueldo > mayor Entonces
                mayor <- sueldo
            FinSi
            Si sueldo < menor Entonces
                menor <- sueldo
            FinSi
        FinSi
        suma <- suma + sueldo
    FinPara
    Escribir "Mayor sueldo: ", mayor
    Escribir "Menor sueldo: ", menor
    Escribir "Total: ", suma
    Escribir "Promedio: ", suma / cantidad
FinAlgoritmo
