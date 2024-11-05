package com.example.clubdeportivo

import android.content.ContentValues
import android.content.Context
//debo importar estos 2
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class AltaClienteDataBaseHelper (context:Context) :
    SQLiteOpenHelper(context,DATABASE_NAME,null,DATABASE_VERSION)
{
        //constantes
        companion object{
            //nombre de base de datos y tablas en maysucula por convención
            private val DATABASE_NAME = "ALTA_CLIENTES.db"
            private val DATABASE_VERSION = 1
            //nombre de la tabla
            private val TABLE_CLIENTES = "Clientes"
            private val COLUMN_ID = "id"
            private val COLUMN_TIPO_SOCIO = "tipo"
        }

    //solo la crea una vez
    override fun onCreate(db: SQLiteDatabase) {
        val createTable = ("CREATE TABLE " + TABLE_CLIENTES + " ("
                + COLUMN_ID + "INTEGER PRIMARY AUTOINCREMENT, "
                + COLUMN_TIPO_SOCIO + "TEXT)")
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS "+ TABLE_CLIENTES)
        //elimina la tabla y la vuelva a crerar
        onCreate(db)
    }
    fun addTipoSocio(tipoSocio: String): Long{
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_TIPO_SOCIO,tipoSocio)
        }
        //sino funciona devuelve un -1
        val success = db.insert(TABLE_CLIENTES,null, values)
        return success
    }

}