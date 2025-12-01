package com.example.pdm_biblioteca

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class LivroHelper(context: Context): SQLiteOpenHelper(context, "biblioteca.db", null, 1){

    companion object {
        const val TABLE_NAME = "livros"
        const val COL_ID = "id"
        const val COL_TITULO = "titulo"
        const val COL_AUTOR = "autor"
        const val COL_ANO = "ano"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
        CREATE TABLE $TABLE_NAME (
            $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
            $COL_TITULO TEXT,
            $COL_AUTOR TEXT,
            $COL_ANO INTEGER
        )
        """
        db.execSQL(createTable)
    }
    override fun onUpgrade(db: SQLiteDatabase, oldVer: Int, newVer: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun inserirLivro(livro: Livro): Long {
        val db = this.writableDatabase
        val contentValues = ContentValues()

        contentValues.put(COL_TITULO, livro.titulo)
        contentValues.put(COL_AUTOR, livro.autor)
        contentValues.put(COL_ANO, livro.ano)
        // O métdo insert retorna o ID da linha criada
        val result = db.insert(TABLE_NAME, null, contentValues)

        db.close()
        return result

    }

    fun listarLivros(): ArrayList<Livro> {
        val lista = ArrayList<Livro>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_NAME", null)
        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID))
                val tit = cursor.getString(cursor.getColumnIndexOrThrow(COL_TITULO))
                val aut = cursor.getString(cursor.getColumnIndexOrThrow(COL_AUTOR))
                val ano = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ANO))

                lista.add(Livro(id, tit, aut, ano))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return lista

    }

    fun atualizarLivro(livro: Livro): Int {
        val db = this.writableDatabase
        val contentValues = ContentValues()

        contentValues.put(COL_TITULO, livro.titulo)
        contentValues.put(COL_AUTOR, livro.autor)
        contentValues.put(COL_ANO, livro.ano)
        // Atualiza ONDE (WHERE) o ID for igual ao ID do objeto
        val sucesso = db.update(TABLE_NAME, contentValues,
            "$COL_ID = ?",

            arrayOf(livro.id.toString()))
        db.close()
        return sucesso

    }

    fun deletarLivro(id: Int): Int {
        val db = this.writableDatabase
        // Deleta ONDE (WHERE) o ID for igual ao parâmetro passado
        val sucesso = db.delete(TABLE_NAME,
            "$COL_ID = ?",

            arrayOf(id.toString()))
        db.close()
        return sucesso

    }


}