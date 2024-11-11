package com.example.clubdeportivo

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.content.ContentValues
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale


data class SocioData(
    val id: String,
    val nombre: String,
    val documento: String,
    val direccion: String,
    val fechaNacimiento: String,
    val fechaIngreso: String
)


class ClubDeportivoDataBaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "CLUB_DEPORTIVO.db"
        private const val DATABASE_VERSION = 3

        private const val TABLE_CLIENTES = "clientes"
        private const val TABLE_NO_SOCIOS = "no_socios"
        private const val TABLE_SOCIOS = "socios"
        private const val TABLE_ACTIVIDADES = "actividades"
        private const val TABLE_NO_SOCIOS_ACTIVIDADES = "no_socios_actividades"
        private const val TABLE_ROLES = "roles"
        private const val TABLE_USUARIOS = "usuarios"
        private const val TABLE_PAGOS_CUOTAS = "pagos_cuotas"
        private const val TABLE_PAGOS_ACTIVIDADES = "pagos_actividades"
    }

    // Definimos la data class para los datos del cliente
    data class ClientData(
        val nombre: String,
        val apellido: String,
        val esSocio: Boolean
    )

    // Clase de datos para actividades
    data class ActivityData(
        val idActividad: Int,
        val nombre: String,
        val costo: Float
    )

    data class ClienteMoroso(
        val clienteId: Int,
        val nombreCompleto:
        String, val diasMora: Int)


    override fun onCreate(db: SQLiteDatabase) {
        // Creación de tablas
        val createClientesTable = """
            CREATE TABLE $TABLE_CLIENTES (
                Id_Cliente INTEGER PRIMARY KEY AUTOINCREMENT,
                Nombre TEXT NOT NULL,
                Apellido TEXT NOT NULL,
                DNI INTEGER NOT NULL,
                Direccion TEXT NOT NULL,
                Fecha_Nacimiento DATE NOT NULL,
                Fecha_Alta DATE NOT NULL,
                Ficha_Medica INTEGER NOT NULL
            )
        """.trimIndent()
        db.execSQL(createClientesTable)

        val createNoSociosTable = """
            CREATE TABLE $TABLE_NO_SOCIOS (
                Id_NoSocio INTEGER PRIMARY KEY AUTOINCREMENT,
                Id_Cliente INTEGER NOT NULL,
                Activo INTEGER DEFAULT 0,
                FOREIGN KEY (Id_Cliente) REFERENCES $TABLE_CLIENTES(Id_Cliente)
            )
        """.trimIndent()
        db.execSQL(createNoSociosTable)

        val createSociosTable = """
            CREATE TABLE $TABLE_SOCIOS (
                Id_Socio INTEGER PRIMARY KEY AUTOINCREMENT,
                Id_Cliente INTEGER NOT NULL,
                Id_Carnet INTEGER DEFAULT 0,
                Activo INTEGER DEFAULT 0,
                Carnet_Emitido INTEGER DEFAULT 0,
                FOREIGN KEY (Id_Cliente) REFERENCES $TABLE_CLIENTES(Id_Cliente)
            )
        """.trimIndent()
        db.execSQL(createSociosTable)

        val createActividadesTable = """
            CREATE TABLE $TABLE_ACTIVIDADES (
                Id_Actividad INTEGER PRIMARY KEY AUTOINCREMENT,
                Nombre TEXT NOT NULL,
                Disponibilidad INTEGER,
                CapacidadActividad INTEGER,
                CapacidadOcupada INTEGER,
                Costo FLOAT NOT NULL
            )
        """.trimIndent()
        db.execSQL(createActividadesTable)

        val createNoSociosActividadesTable = """
            CREATE TABLE $TABLE_NO_SOCIOS_ACTIVIDADES (
                Id_Actividad INTEGER,
                Id_NoSocio INTEGER,
                PRIMARY KEY (Id_Actividad, Id_NoSocio),
                FOREIGN KEY (Id_Actividad) REFERENCES $TABLE_ACTIVIDADES(Id_Actividad),
                FOREIGN KEY (Id_NoSocio) REFERENCES $TABLE_NO_SOCIOS(Id_NoSocio)
            )
        """.trimIndent()
        db.execSQL(createNoSociosActividadesTable)

        val createRolesTable = """
            CREATE TABLE $TABLE_ROLES (
                RolUsu INTEGER PRIMARY KEY,
                Descripcion TEXT
            )
        """.trimIndent()
        db.execSQL(createRolesTable)

        val createUsuariosTable = """
            CREATE TABLE $TABLE_USUARIOS (
                CodUsu INTEGER PRIMARY KEY AUTOINCREMENT,
                NombreUsu TEXT,
                PassUsu TEXT,
                RolUsu INTEGER,
                Activo INTEGER DEFAULT 1,
                FOREIGN KEY (RolUsu) REFERENCES $TABLE_ROLES(RolUsu)
            )
        """.trimIndent()
        db.execSQL(createUsuariosTable)

        val createPagosCuotasTable = """
            CREATE TABLE $TABLE_PAGOS_CUOTAS (
                Id_Cuota INTEGER PRIMARY KEY AUTOINCREMENT,
                Descripcion TEXT NOT NULL,
                Monto FLOAT NOT NULL,
                Fecha_Pago DATE NOT NULL,
                Fecha_Vencimiento DATE NOT NULL,
                Id_Socio INTEGER,
                FOREIGN KEY (Id_Socio) REFERENCES $TABLE_SOCIOS(Id_Socio)
            )
        """.trimIndent()
        db.execSQL(createPagosCuotasTable)

        val createPagosActividadesTable = """
        CREATE TABLE $TABLE_PAGOS_ACTIVIDADES (
            Id_Cuota INTEGER PRIMARY KEY AUTOINCREMENT,
            Descripcion TEXT NOT NULL,
            Monto FLOAT NOT NULL,
            Fecha_Pago DATE NOT NULL,
            Fecha_Vencimiento DATE NOT NULL,
            Id_Actividad INTEGER,
            Id_NoSocio INTEGER,  -- Este es el campo correcto
            FOREIGN KEY (Id_Actividad) REFERENCES $TABLE_ACTIVIDADES(Id_Actividad),
            FOREIGN KEY (Id_NoSocio) REFERENCES $TABLE_NO_SOCIOS(Id_NoSocio)
        )
         """.trimIndent()

        db.execSQL(createPagosActividadesTable)

        // Inserción de datos

        // Inserción de datos en la tabla roles
        db.execSQL("INSERT INTO roles VALUES (120, 'Administrador')")
        db.execSQL("INSERT INTO roles VALUES (121, 'Empleado')")

        // Inserción de datos en la tabla usuarios
        db.execSQL("INSERT INTO usuarios (CodUsu, NombreUsu, PassUsu, RolUsu) VALUES (29, 'prueba', '123456', 121)")
        db.execSQL("INSERT INTO usuarios (CodUsu, NombreUsu, PassUsu, RolUsu) VALUES (30, 'cristian1', '123456', 121)")
        db.execSQL("INSERT INTO usuarios (CodUsu, NombreUsu, PassUsu, RolUsu) VALUES (31, 'cristian2', '123456', 121)")
        db.execSQL("INSERT INTO usuarios (CodUsu, NombreUsu, PassUsu, RolUsu) VALUES (32, 'antonio', '123456', 121)")
        db.execSQL("INSERT INTO usuarios (CodUsu, NombreUsu, PassUsu, RolUsu) VALUES (33, 'daniel', '123456', 121)")
        db.execSQL("INSERT INTO usuarios (CodUsu, NombreUsu, PassUsu, RolUsu) VALUES (34, 'damian', '123456', 121)")
        db.execSQL("INSERT INTO usuarios (CodUsu, NombreUsu, PassUsu, RolUsu) VALUES (26, 'admin', 'admin', 120)")

        // Inserción de datos en la tabla clientes
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Juan', 'Perez', 12345678, 'Avellaneda 223. CABA', '1980-05-10', '2020-01-01', 1)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Roberto', 'González', 19876540, 'Patagones 532, Lanús', '1979-05-10', '2020-01-02', 1)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('María', 'Rodriguez', 18765432, 'Mitre 12343, Quilmes', '1985-07-15', '2020-01-03', 0)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Isabel', 'Vazquez', 21234567, 'Rivadavia 2322, Haedo', '1984-07-15', '2020-01-04', 0)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Luis', 'Martínez', 25678914, 'San Antonio 2323, CABA', '1978-02-20', '2021-01-05', 1)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Eduardo', 'Ramirez', 14142134, 'Belgrano 2323, Moreno', '1977-02-20', '2021-01-06', 1)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Ana', 'García', 36812345, 'Mansilla 4333. Ituzaingó', '1990-09-25', '2021-01-07', 0)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Silvia', 'Castro', 24567891, 'Latorre 3343, La Plata', '1993-09-25', '2021-01-08', 0)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Carlos', 'López', 32165498, 'Montevideo 2323, CABA', '1983-11-30', '2021-01-09', 1)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Alberto', 'Suarez', 16549872, 'Gounot 2232, Loma Hermmosa', '1981-11-30', '2022-01-10', 1)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Laura', 'Diaz', 25498731, 'Alma Fuerte 22323, Castelar', '1989-03-05', '2022-01-11', 0)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Laura', 'Molina', 36543217, 'Av. de Mayo 2322, Ramos Mejia', '1986-03-05', '2022-01-12', 0)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Pedro', 'Sanchez', 15926347, 'Formosa 2323, CABA', '1975-04-15', '2023-01-13', 1)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('David', 'Ortiz', 37539518, 'Rio de Janeiro 2232, CABA', '1980-04-15', '2023-01-14', 1)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Sofía', 'Romero', 17495148, 'Sullivan 23233, Padua', '1992-08-20', '2023-01-15', 0)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Ana', 'Navarro', 11592634, 'Pavon 2323, Moron', '1995-08-20', '2023-01-16', 0)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Daniel', 'Torres', 36985214, 'Santa Fe 2323, Paso del Rey', '1987-10-25', '2023-01-17', 1)")
        db.execSQL("INSERT INTO clientes (Nombre, Apellido, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta, Ficha_Medica) VALUES ('Javier', 'Medina', 18527419, 'Zarate 2323, CABA', '1973-10-25', '2024-01-18', 1)")

        // Inserción de datos en la tabla socios
        db.execSQL("INSERT INTO socios (Id_Socio, Id_Cliente, Id_Carnet, Activo, Carnet_Emitido) VALUES (1, 1, 1, 0, 0)")
        db.execSQL("INSERT INTO socios (Id_Socio, Id_Cliente, Id_Carnet, Activo, Carnet_Emitido) VALUES (2, 3, 2, 0, 0)")
        db.execSQL("INSERT INTO socios (Id_Socio, Id_Cliente, Id_Carnet, Activo, Carnet_Emitido) VALUES (3, 5, 3, 0, 0)")
        db.execSQL("INSERT INTO socios (Id_Socio, Id_Cliente, Id_Carnet, Activo, Carnet_Emitido) VALUES (4, 7, 4, 0, 0)")
        db.execSQL("INSERT INTO socios (Id_Socio, Id_Cliente, Id_Carnet, Activo, Carnet_Emitido) VALUES (5, 9, 5, 0, 0)")
        db.execSQL("INSERT INTO socios (Id_Socio, Id_Cliente, Id_Carnet, Activo, Carnet_Emitido) VALUES (6, 11, 6, 0, 0)")
        db.execSQL("INSERT INTO socios (Id_Socio, Id_Cliente, Id_Carnet, Activo, Carnet_Emitido) VALUES (7, 13, 7, 0, 0)")
        db.execSQL("INSERT INTO socios (Id_Socio, Id_Cliente, Id_Carnet, Activo, Carnet_Emitido) VALUES (8, 15, 8, 0, 0)")
        db.execSQL("INSERT INTO socios (Id_Socio, Id_Cliente, Id_Carnet, Activo, Carnet_Emitido) VALUES (9, 17, 9, 0, 0)")

        // Inserción de datos en la tabla no_socios
        db.execSQL("INSERT INTO no_socios (Id_NoSocio, Id_Cliente, Activo) VALUES (1, 2, 0)")
        db.execSQL("INSERT INTO no_socios (Id_NoSocio, Id_Cliente, Activo) VALUES (2, 4, 0)")
        db.execSQL("INSERT INTO no_socios (Id_NoSocio, Id_Cliente, Activo) VALUES (3, 6, 0)")
        db.execSQL("INSERT INTO no_socios (Id_NoSocio, Id_Cliente, Activo) VALUES (4, 8, 0)")
        db.execSQL("INSERT INTO no_socios (Id_NoSocio, Id_Cliente, Activo) VALUES (5, 10, 0)")
        db.execSQL("INSERT INTO no_socios (Id_NoSocio, Id_Cliente, Activo) VALUES (6, 12, 0)")
        db.execSQL("INSERT INTO no_socios (Id_NoSocio, Id_Cliente, Activo) VALUES (7, 14, 0)")
        db.execSQL("INSERT INTO no_socios (Id_NoSocio, Id_Cliente, Activo) VALUES (8, 16, 0)")
        db.execSQL("INSERT INTO no_socios (Id_NoSocio, Id_Cliente, Activo) VALUES (9, 18, 0)")


        // Inserción de datos en la tabla actividades
        db.execSQL("INSERT INTO actividades (Nombre, Disponibilidad, Costo, capacidadActividad, capacidadOcupada) VALUES ('Fútbol', 1, 500.00, 5, 2)")
        db.execSQL("INSERT INTO actividades (Nombre, Disponibilidad, Costo, capacidadActividad, capacidadOcupada) VALUES ('Natación', 1, 1000.00, 4, 2)")
        db.execSQL("INSERT INTO actividades (Nombre, Disponibilidad, Costo, capacidadActividad, capacidadOcupada) VALUES ('Yoga', 1, 300.00, 5, 2)")
        db.execSQL("INSERT INTO actividades (Nombre, Disponibilidad, Costo, capacidadActividad, capacidadOcupada) VALUES ('Tennis', 1, 600.00, 3, 1)")
        db.execSQL("INSERT INTO actividades (Nombre, Disponibilidad, Costo, capacidadActividad, capacidadOcupada) VALUES ('Basket', 1, 450.00, 4, 2)")

        // Inserción de datos en la tabla PAGOS_CUOTAS
        db.execSQL("INSERT INTO PAGOS_CUOTAS (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Socio) VALUES ('Actividad: FULL ACCESS - Costo: $25000 - Forma de pago: Tarjeta (1 cuota)', 25000, '2024-06-08', '2024-07-08', 1)")
        db.execSQL("INSERT INTO PAGOS_CUOTAS (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Socio) VALUES ('Actividad: FULL ACCESS - Costo: $25000 - Forma de pago: Tarjeta (3 cuotas)', 25000, '2024-06-02', '2024-07-02', 2)")
        db.execSQL("INSERT INTO PAGOS_CUOTAS (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Socio) VALUES ('Actividad: FULL ACCESS - Costo: $25000 - Forma de pago: Efectivo', 25000, '2024-06-01', '2024-07-01', 3)")
        db.execSQL("INSERT INTO PAGOS_CUOTAS (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Socio) VALUES ('Actividad: FULL ACCESS - Costo: $25000 - Forma de pago: Tarjeta (1 cuota)', 25000, '2024-06-03', '2024-07-03', 4)")
        db.execSQL("INSERT INTO PAGOS_CUOTAS (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Socio) VALUES ('Actividad: FULL ACCESS - Costo: $25000 - Forma de pago: Tarjeta (3 cuotas)', 25000, '2024-01-08', '2024-02-08', 5)")
        db.execSQL("INSERT INTO PAGOS_CUOTAS (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Socio) VALUES ('Actividad: FULL ACCESS - Costo: $25000 - Forma de pago: Efectivo', 25000, '2024-02-08', '2024-03-08', 6)")
        db.execSQL("INSERT INTO PAGOS_CUOTAS (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Socio) VALUES ('Actividad: FULL ACCESS - Costo: $25000 - Forma de pago: Efectivo', 25000, '2021-04-08', '2021-05-08', 7)")
        db.execSQL("INSERT INTO PAGOS_CUOTAS (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Socio) VALUES ('Actividad: FULL ACCESS - Costo: $25000 - Forma de pago: Tarjeta (6 cuotas)', 25000, '2024-06-08', '2024-07-08', 8)")
        db.execSQL("INSERT INTO PAGOS_CUOTAS (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Socio) VALUES ('Actividad: FULL ACCESS - Costo: $25000 - Forma de pago: Efectivo', 25000, '2024-06-08', '2024-07-08', 9)")

        // Inserción de datos en la tabla PAGOS_ACTIVIDADES
        db.execSQL("INSERT INTO PAGOS_ACTIVIDADES (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Actividad,  Id_NoSocio) VALUES ('Actividad: Fútbol - Costo: $500 - Forma de pago: Tarjeta (1 cuota)', 500, '2024-05-30', '2024-05-30',1, 1)")
        db.execSQL("INSERT INTO PAGOS_ACTIVIDADES (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Actividad, Id_NoSocio) VALUES ('Actividad: Fútbol - Costo: $500 - Forma de pago: Tarjeta (3 cuotas)', 500, '2024-06-01', '2024-06-01',1, 2)")
        db.execSQL("INSERT INTO PAGOS_ACTIVIDADES (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Actividad, Id_NoSocio) VALUES ('Actividad: Natación - Costo: $1000 - Forma de pago: Tarjeta (6 cuotas)', 1000, '2024-06-02', '2024-06-02',2, 3)")
        db.execSQL("INSERT INTO PAGOS_ACTIVIDADES (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Actividad, Id_NoSocio) VALUES ('Actividad: Natación - Costo: $1000 - Forma de pago: Efectivo', 1000, '2024-06-03', '2024-06-03',2, 4)")
        db.execSQL("INSERT INTO PAGOS_ACTIVIDADES (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Actividad, Id_NoSocio) VALUES ('Actividad: Yoga - Costo: $300 - Forma de pago: Tarjeta (1 cuota)', 300, '2024-06-04', '2024-06-04',3, 5)")
        db.execSQL("INSERT INTO PAGOS_ACTIVIDADES (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Actividad, Id_NoSocio) VALUES ('Actividad: Yoga - Costo: $300 - Forma de pago: Efectivo', 300, '2024-06-05', '2024-06-05',3, 6)")
        db.execSQL("INSERT INTO PAGOS_ACTIVIDADES (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Actividad, Id_NoSocio) VALUES ('Actividad: Tennis - Costo: $600 - Forma de pago: Efectivo', 600, '2024-06-06', '2024-06-06',4, 7)")
        db.execSQL("INSERT INTO PAGOS_ACTIVIDADES (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Actividad, Id_NoSocio) VALUES ('Actividad: Basket - Costo: $450.50 - Forma de pago: Tarjeta (3 cuotas)', 450.50, '2024-06-07', '2024-06-07',5, 8)")
        db.execSQL("INSERT INTO PAGOS_ACTIVIDADES (Descripcion, Monto, Fecha_Pago, Fecha_Vencimiento, Id_Actividad, Id_NoSocio) VALUES ('Actividad: Basket - Costo: $450.50 - Forma de pago: Tarjeta (6 cuotas)', 450.50, '2024-06-08', '2024-06-08',5, 9)")

        // Inserción de datos en la tabla no_socios_actividades
        db.execSQL("INSERT INTO no_socios_actividades (id_actividad, id_nosocio) VALUES (1, 1)")
        db.execSQL("INSERT INTO no_socios_actividades (id_actividad, id_nosocio) VALUES (1, 2)")
        db.execSQL("INSERT INTO no_socios_actividades (id_actividad, id_nosocio) VALUES (2, 3)")
        db.execSQL("INSERT INTO no_socios_actividades (id_actividad, id_nosocio) VALUES (2, 4)")
        db.execSQL("INSERT INTO no_socios_actividades (id_actividad, id_nosocio) VALUES (3, 5)")
        db.execSQL("INSERT INTO no_socios_actividades (id_actividad, id_nosocio) VALUES (3, 6)")
        db.execSQL("INSERT INTO no_socios_actividades (id_actividad, id_nosocio) VALUES (4, 7)")
        db.execSQL("INSERT INTO no_socios_actividades (id_actividad, id_nosocio) VALUES (5, 8)")
        db.execSQL("INSERT INTO no_socios_actividades (id_actividad, id_nosocio) VALUES (5, 9)")

    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_PAGOS_ACTIVIDADES")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_PAGOS_CUOTAS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USUARIOS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_ROLES")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NO_SOCIOS_ACTIVIDADES")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_ACTIVIDADES")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_SOCIOS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NO_SOCIOS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_CLIENTES")
        onCreate(db)
    }

    fun getActividadesClientes(): List<String> {
        val actividadesClientes = mutableListOf<String>()
        val db = this.readableDatabase
        val query = """
        SELECT 
            actividades.Nombre AS "Actividad",
            clientes.Apellido || ' ' || clientes.Nombre AS "Apellido y Nombre",
            pagos_actividades.Fecha_Vencimiento AS "Fecha Vencimiento"
        FROM pagos_actividades
        JOIN no_socios ON pagos_actividades.Id_NoSocio = no_socios.Id_NoSocio
        JOIN clientes ON no_socios.Id_Cliente = clientes.Id_Cliente
        JOIN actividades ON pagos_actividades.Id_Actividad = actividades.Id_Actividad
        ORDER BY pagos_actividades.Id_Cuota DESC
    """

        val cursor = db.rawQuery(query, null)
        if (cursor.moveToFirst()) {
            do {
                val actividad = cursor.getString(cursor.getColumnIndexOrThrow("Actividad"))
                val nombreCompleto = cursor.getString(cursor.getColumnIndexOrThrow("Apellido y Nombre"))
                val rawFechaVencimiento = cursor.getString(cursor.getColumnIndexOrThrow("Fecha Vencimiento"))

                // Formatear la fecha
                val fechaVencimiento = formatFechaManually(rawFechaVencimiento)

                // Crear el texto formateado en el orden deseado: Actividad, Apellido y Nombre, Fecha de Vencimiento
                val formattedText = String.format("%-20s%-25s%s", actividad, nombreCompleto, fechaVencimiento)
                actividadesClientes.add(formattedText)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return actividadesClientes
    }






    fun formatFechaManually(rawDate: String): String {
        return if (rawDate.contains("-")) {
            // Split the date by "-" and rearrange to dd-MM-yy
            val parts = rawDate.split("-")
            "${parts[2]}-${parts[1]}-${parts[0].takeLast(2)}"
        } else {
            rawDate // Return as-is if unexpected format
        }
    }









    fun validateUser(username: String, password: String): Boolean {
        val db = this.readableDatabase
        val query = "SELECT * FROM usuarios WHERE NombreUsu = ? AND PassUsu = ? AND Activo = 1"
        val cursor = db.rawQuery(query, arrayOf(username, password))

        val isValid = cursor.count > 0
        cursor.close()
        return isValid
    }

    fun getSocioData(memberNumber: String): SocioData? {
        val db = this.readableDatabase
        val query = """
            SELECT Id_Cliente, Nombre || ' ' || Apellido AS NombreCompleto, DNI, Direccion, Fecha_Nacimiento, Fecha_Alta
            FROM clientes
            WHERE Id_Cliente = ?
        """
        val cursor = db.rawQuery(query, arrayOf(memberNumber))

        return if (cursor.moveToFirst()) {
            val id = cursor.getString(cursor.getColumnIndexOrThrow("Id_Cliente"))
            val nombreCompleto = cursor.getString(cursor.getColumnIndexOrThrow("NombreCompleto"))
            val documento = cursor.getString(cursor.getColumnIndexOrThrow("DNI"))
            val direccion = cursor.getString(cursor.getColumnIndexOrThrow("Direccion"))
            val fechaNacimiento = cursor.getString(cursor.getColumnIndexOrThrow("Fecha_Nacimiento"))
            val fechaIngreso = cursor.getString(cursor.getColumnIndexOrThrow("Fecha_Alta"))

            SocioData(id, nombreCompleto, documento, direccion, fechaNacimiento, fechaIngreso)
        } else {
            null
        }.also {
            cursor.close()
            db.close()
        }
    }

    fun insertCliente(nombre: String, apellido: String, documento: Int, direccion: String, fechaNacimiento: String, fichaMedica: Boolean): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("Nombre", nombre)
            put("Apellido", apellido)
            put("DNI", documento)
            put("Direccion", direccion)
            put("Fecha_Nacimiento", fechaNacimiento)
            put("Ficha_Medica", if (fichaMedica) 1 else 0)
            put("Fecha_Alta", System.currentTimeMillis()) // Puedes ajustar el formato según tu necesidad
        }
        return db.insert(TABLE_CLIENTES, null, values)
    }

    fun insertSocio(idCliente: Int): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("Id_Cliente", idCliente)
            put("Activo", 1)
        }
        return db.insert(TABLE_SOCIOS, null, values)
    }

    fun insertNoSocio(idCliente: Int): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("Id_Cliente", idCliente)
            put("Activo", 1)
        }
        return db.insert(TABLE_NO_SOCIOS, null, values)
    }

    //Pagos
    // Verificar si el cliente es socio
    fun isSocio(clientNumber: Int): Boolean {
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT COUNT(*) FROM socios WHERE Id_Cliente = ?", arrayOf(clientNumber.toString()))
        val isSocio = if (cursor.moveToFirst()) cursor.getInt(0) > 0 else false
        cursor.close()
        return isSocio
    }

    fun insertPaymentCuota(clientNumber: Int, activity: String, paymentMethod: String, cost: Float, fechaVencimiento: String): Boolean{
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put("Descripcion", "Actividad: $activity - Costo: $$cost - Forma de pago: $paymentMethod")
            put("Monto", cost)
            put("Fecha_Pago", getCurrentDate())
            put("Fecha_Vencimiento", fechaVencimiento)
            put("Id_Socio", clientNumber)
        }
        val success = db.insert("pagos_cuotas", null, values) != -1L
        db.close()
        return success
    }

    fun insertPaymentActividad(idNoSocio: Int, idActividad: Int, activity: String, paymentMethod: String, cost: Float, fechaVencimiento: String): Boolean {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put("Descripcion", "Actividad: $activity - Costo: $$cost - Forma de pago: $paymentMethod")
            put("Monto", cost)
            put("Fecha_Pago", getCurrentDate())
            put("Fecha_Vencimiento", fechaVencimiento)
            put("Id_NoSocio", idNoSocio)
            put("Id_Actividad", idActividad)
        }
        val success = db.insert("pagos_actividades", null, values) != -1L
        db.close()
        return success
    }



    // Métodos para obtener fechas
    public fun getCurrentDate(): String {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH) + 1
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        return "$year-${String.format("%02d", month)}-${String.format("%02d", day)}"
    }

    public fun getOneMonthLaterDate(): String {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.MONTH, 1)
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH) + 1
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        return "$year-${String.format("%02d", month)}-${String.format("%02d", day)}"
    }

    // Método para obtener datos del cliente
    fun getClientData(clientNumber: Int): ClientData? {
        val db = this.readableDatabase
        val query = """
        SELECT clientes.Nombre, clientes.Apellido,
        CASE WHEN socios.Id_Cliente IS NOT NULL THEN 1 ELSE 0 END AS esSocio
        FROM clientes
        LEFT JOIN socios ON clientes.Id_Cliente = socios.Id_Cliente
        WHERE clientes.Id_Cliente = ?
    """
        val cursor = db.rawQuery(query, arrayOf(clientNumber.toString()))

        return if (cursor.moveToFirst()) {
            val nombre = cursor.getString(cursor.getColumnIndexOrThrow("Nombre"))
            val apellido = cursor.getString(cursor.getColumnIndexOrThrow("Apellido"))
            val esSocio = cursor.getInt(cursor.getColumnIndexOrThrow("esSocio")) == 1
            cursor.close()
            ClientData(nombre, apellido, esSocio)
        } else {
            cursor.close()
            null
        }
    }




    // Método en ClubDeportivoDataBaseHelper
    fun getAvailableActivities(): List<ActivityData> {
        val db = this.readableDatabase
        val activities = mutableListOf<ActivityData>()

        // Consulta para obtener id, nombre y costo de las actividades
        val query = "SELECT Id_Actividad, Nombre, Costo FROM actividades WHERE Disponibilidad = 1"
        val cursor = db.rawQuery(query, null)

        if (cursor.moveToFirst()) {
            do {
                val idActividad = cursor.getInt(cursor.getColumnIndexOrThrow("Id_Actividad"))
                val nombre = cursor.getString(cursor.getColumnIndexOrThrow("Nombre"))
                val costo = cursor.getFloat(cursor.getColumnIndexOrThrow("Costo"))
                activities.add(ActivityData(idActividad, nombre, costo))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return activities
    }


    fun getActivityCost(activityName: String): Float? {
        val db = this.readableDatabase
        val query = "SELECT Costo FROM actividades WHERE Nombre = ?"
        val cursor = db.rawQuery(query, arrayOf(activityName))

        return if (cursor.moveToFirst()) {
            val cost = cursor.getFloat(cursor.getColumnIndexOrThrow("Costo"))
            cursor.close()
            cost
        } else {
            cursor.close()
            null
        }
    }

    //moroso
    fun obtenerClientesMorosos(): List<ClienteMoroso> {
        val clientesMorosos = mutableListOf<ClienteMoroso>()
        val db = this.readableDatabase
        val query = """
        SELECT c.Id_Cliente AS clienteId,
               c.Apellido || ' ' || c.Nombre AS nombreCompleto,
               CASE 
                   WHEN MAX(p.Fecha_Vencimiento) < DATE('now') 
                   THEN CAST((JULIANDAY(DATE('now')) - JULIANDAY(MAX(p.Fecha_Vencimiento))) AS INTEGER)
                   ELSE 0 
               END AS diasMora
        FROM clientes AS c
        JOIN pagos_cuotas AS p ON c.Id_Cliente = p.Id_Socio
        GROUP BY c.Id_Cliente, c.Apellido, c.Nombre
        HAVING diasMora > 0
    """
        val cursor = db.rawQuery(query, null)
        if (cursor.moveToFirst()) {
            do {
                val clienteId = cursor.getInt(cursor.getColumnIndexOrThrow("clienteId"))
                val nombreCompleto = cursor.getString(cursor.getColumnIndexOrThrow("nombreCompleto"))
                val diasMora = cursor.getInt(cursor.getColumnIndexOrThrow("diasMora"))

                clientesMorosos.add(ClienteMoroso(clienteId, nombreCompleto, diasMora))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return clientesMorosos
    }

    //var isAdmin: Boolean = false  // Variable para almacenar si el usuario es administrador


    // Método para validar el usuario y verificar si es admin
    fun validateUserAndCheckAdmin(username: String, password: String): Boolean {
        val db = this.readableDatabase
        val query = "SELECT RolUsu FROM $TABLE_USUARIOS WHERE NombreUsu = ? AND PassUsu = ?"
        val cursor = db.rawQuery(query, arrayOf(username, password))

        return if (cursor.moveToFirst()) {
            val rolUsuario = cursor.getInt(cursor.getColumnIndexOrThrow("RolUsu"))
            App.isAdmin = (rolUsuario == 120) // Guardamos si es admin
            cursor.close()
            true // Usuario válido
        } else {
            cursor.close()
            false // Usuario no encontrado
        }
    }

    fun getActivityIdByName(activityName: String): Int? {
        val db = this.readableDatabase
        val query = "SELECT Id_Actividad FROM actividades WHERE Nombre = ?"
        val cursor = db.rawQuery(query, arrayOf(activityName))

        return if (cursor.moveToFirst()) {
            val idActividad = cursor.getInt(cursor.getColumnIndexOrThrow("Id_Actividad"))
            cursor.close()
            idActividad
        } else {
            cursor.close()
            null
        }
    }

    fun getNoSocioIdByClientNumber(clientNumber: Int): Int? {
        val db = this.readableDatabase
        val query = "SELECT Id_NoSocio FROM no_socios WHERE Id_Cliente = ?"
        val cursor = db.rawQuery(query, arrayOf(clientNumber.toString()))

        return if (cursor.moveToFirst()) {
            val idNoSocio = cursor.getInt(cursor.getColumnIndexOrThrow("Id_NoSocio"))
            cursor.close()
            idNoSocio
        } else {
            cursor.close()
            null
        }
    }





}
