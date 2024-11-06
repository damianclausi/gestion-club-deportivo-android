package com.example.clubdeportivo

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ClubDeportivoDataBaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private val DATABASE_NAME = "CLUB_DEPORTIVO.db"
        private val DATABASE_VERSION = 1

        private val TABLE_CLIENTES = "Clientes"
        private val COLUMN_CLIENTES_ID = "id"
        private val COLUMN_TIPO_SOCIO = "tipo"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = ("CREATE TABLE " + TABLE_CLIENTES + " ("
                + COLUMN_CLIENTES_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_TIPO_SOCIO + " TEXT)")
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CLIENTES)
        onCreate(db)
    }

    fun addTipoSocio(tipoSocio: String): Long {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_TIPO_SOCIO, tipoSocio)
        }
        val success = db.insert(TABLE_CLIENTES, null, values)
        return success
    }
}
