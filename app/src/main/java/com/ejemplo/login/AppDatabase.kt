package com.ejemplo.login

import android.content.Context         // Acceso al contexto de Android.
import androidx.room.Database         // Anotación para definir la base de datos.
import androidx.room.Room             // Permite construir la base de datos.
import androidx.room.RoomDatabase     // Clase base de las bases de datos Room.

@Database(
    // Lista de entidades (tablas) que contiene la base de datos.
    // Videojuego::class hace referencia a la clase Videojuego.
    entities = [Videojuego::class],

    version = 1,

    // Indica que no se exportará el esquema de la base de datos
    // a un archivo JSON durante la compilación.
    exportSchema = false
)

// Clase abstracta que hereda de RoomDatabase. (:) aquí indican herencia
abstract class AppDatabase : RoomDatabase() {

    // Método abstracto que devuelve el DAO de Videojuego.
    // Permite acceder a las operaciones de la tabla:
    abstract fun videojuegoDao(): VideojuegoDao

    /*
     * companion object:
     * Permite acceder a sus propiedades y métodos sin tener
     * que crear previamente un objeto de la clase AppDatabase.
     */
    companion object {

        // @Volatile garantiza la visibilidad de los cambios entre diferentes hilos.
        @Volatile

        // AppDatabase?: puede contener una instancia o null.
        private var INSTANCE: AppDatabase? = null

        /*
         * Si la BD ya existe, devuelve la instancia almacenada.
         * Si no existe, la crea y almacena.
         */
        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(

                    // Evita mantener referencias innecesarias
                    // a una Activity que pueda ser destruida.
                    context.applicationContext,

                    // Clase que representa la base de datos.
                    AppDatabase::class.java,
                    "login.db" //nombre de la BD real
                ).build().also { INSTANCE = it }
            }
        }
    }
}
