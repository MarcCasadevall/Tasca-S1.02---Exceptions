Gestión de Ventas con Excepciones

Descripción: Aplicación sencilla en Java para gestionar ventas de productos. Permite agregar productos a una venta, calcular el total y manejar errores comunes como ventas vacías o accesos a posiciones inexistentes en listas.

📌 Enunciado

Crear clase Product con name y price.

Crear clase Sale con:

Lista de productos (ArrayList<Product>).

totalPrice.

Método calculateTotal() que:

Lanza EmptySaleException si no hay productos.

Suma los precios si hay productos.

Crear EmptySaleException como excepción personalizada (primero Exception, luego RuntimeException).

Probar también IndexOutOfBoundsException al acceder a un índice inválido y capturar el error.

✨ Funcionalidades

Agregar productos a una venta.

Calcular total de la venta con control de errores.

Capturar errores comunes de listas y ventas vacías.

🛠 Tecnologías

Java (JDK 11+)

ArrayList para almacenar productos

Excepciones personalizadas y de Java


Probar:

Calcular total sin productos → EmptySaleException.

Acceder a índice inválido → IndexOutOfBoundsException.

Agregar productos y calcular total correctamente.

📸 Demo

Consola mostrando:

Error por venta vacía.

Error por índice fuera de rango.

Total correcto después de agregar productos.

🧩 Diagrama y decisiones técnicas

Clases principales:

Product: nombre y precio.

Sale: lista de productos, total y método de cálculo.

Decisiones:

ArrayList por facilidad de manejo y acceso por índice.

EmptySaleException separa la lógica de errores.

IndexOutOfBoundsException para enseñar control de errores comunes.
