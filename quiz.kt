
// Data class que representa la entidad Huésped 

data class Huesped(
    // atributos
    // número de documento del huésped
    val documento: String,
    //  nombres completos del huésped
    val nombres: String,
    //  número de teléfono del huésped
    val telefono: String,
    // correo electrónico del huésped
    val correo: String
)

// Función principal del programa se hace uso de la funcion main
fun main() {
    
    println(" REGISTRO DE HUÉSPED ")// mensaje que se muestra en la consola de bienvenida 

    // se valida el ingreso del documento y que este no sea vacio
    var documento: String// variable que almacenará el documento

    // Estructura do-while 
    do {
        print("Ingrese número de documento: ")// solicita el número de documento 
        
        documento = readLine().toString()// readLine() lee el dato ingresado 
        // toString() convierte el valor ingresado a  String
        if (documento.isBlank()) {
            println("Error: El documento no puede estar vacío.")
        }// validacion de espacios o vacio

    } while (documento.isBlank())// repite el ciclo hasta que tenga un valor valido 

    // VALIDACIÓN DE LOS NOMBRES
    var nombres: String
    do {
        print("Ingrese nombres completos: ")
        nombres = readLine().toString()
        // valida que el nombre no esté vacío
        if (nombres.isBlank()) {
            println("Error: El nombre no puede estar vacío.")
        }
    } while (nombres.isBlank())

    // VALIDACIÓN DEL TELÉFONO
    var telefono: String
    do {
        print("Ingrese número de teléfono: ")
        telefono = readLine().toString()
        // all { it.isDigit() } verifica que cada carácter sea un número
        if (!telefono.all { it.isDigit() } || telefono.isBlank()) {
            println("Error: El teléfono debe contener solo números.")
        }
    } while (!telefono.all { it.isDigit() } || telefono.isBlank())

    // VALIDACIÓN DEL CORREO ELECTRÓNICO
    // Validación básica: debe contener '@' y '.'
    var correo: String
    do {
        print("Ingrese correo electrónico: ")
        correo = readLine().toString()

        // Se valida que contenga los caracteres básicos @ .
        if (!correo.contains("@") || !correo.contains(".")) {
            println("Error: Ingrese un correo electrónico válido.")
        }
    } while (!correo.contains("@") || !correo.contains("."))

    
    // CREACIÓN DEL OBJETO
    // Se instancia la data class Huesped con los datos ingresados

    val huesped = Huesped(
        documento,  // asigna el documento validado
        nombres,    // asignan los nombres validados
        telefono,   // asigna el teléfono validado
        correo      // asigna el correo validado
    )

    // MOSTRAR RESUMEN DEL REGISTRO
    // Se accede a las propiedades del objeto usando el operador punto
    println("\n REGISTRO EXITOSO ")

    // Se imprime cada atributo del objeto huesped
    println("Documento: ${huesped.documento}")
    println("Nombres: ${huesped.nombres}")
    println("Teléfono: ${huesped.telefono}")
    println("Correo: ${huesped.correo}")

    // Fin del programa
}