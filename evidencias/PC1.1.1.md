Walter Loza
Practica Stacks 3 - Ejercicios

3.01 · Registro de números
Enunciado: implementar un registro de enteros que permita insertar, retirar y consultar el último valor. Informar Pila vacía ante una extracción o consulta sin elementos. Mostrar el tamaño final.

Orientación: distinguir consulta de extracción.


![alt text](assets/1.png)


3.02 · Inversión de caracteres
Enunciado: implementar reverse(String text) para invertir una cadena no nula mediante una pila de caracteres. Conservar espacios y distinguir mayúsculas. Limitar las entradas a caracteres ASCII.


![alt text](assets/2.png)


3.03 · Extracción de los últimos k elementos
Enunciado: implementar un método que reciba una pila y un entero k no negativo. Retirar hasta k elementos y retornar un arreglo en orden de extracción. Si k supera el tamaño, retirar únicamente los disponibles. No modificar la pila cuando k sea cero.


![alt text](assets/3.png)


3.04 · Pila de capacidad fija
Enunciado: implementar una clase propia para enteros con arreglo de capacidad positiva, push, pop, peek, size e isEmpty. Rechazar inserciones cuando esté llena y extracciones cuando esté vacía mediante excepciones. Conservar el estado ante operaciones rechazadas.


![alt text](assets/4.png)


3.05 · Conversión decimal a binario
Enunciado: convertir un entero no negativo a su representación binaria sin utilizar Integer.toBinaryString. Retornar 0 para la entrada cero.

Guía de construcción: dividir sucesivamente entre dos, apilar cada residuo y extraer los residuos para construir la cadena.


![alt text](assets/5.png)


3.06 · Copia independiente de una pila
Enunciado: implementar un método que reciba una pila de enteros y retorne otra con el mismo orden LIFO, conservando la original. Utilizar exclusivamente operaciones de pila para acceder a los elementos. No utilizar constructores de copia ni iteradores.

Guía de construcción: utilizar una pila auxiliar para invertir temporalmente el orden y restaurar los elementos mientras se construye la copia.


![alt text](assets/6.png)


3.07 · Eliminación de un valor
Enunciado: eliminar todas las apariciones de un entero objetivo en una pila, conservando el orden relativo de los restantes. Retornar la cantidad eliminada. Utilizar operaciones de pila y una pila auxiliar, sin acceso por índice.

Guía de construcción: transferir únicamente los valores que deben conservarse y restaurar su orden mediante una segunda transferencia.


![alt text](assets/7.png)


