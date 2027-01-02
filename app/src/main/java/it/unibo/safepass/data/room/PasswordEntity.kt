package it.unibo.safepass.data.room

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "password",
    foreignKeys = [
        ForeignKey(
            entity = CategoriaEntity::class, //la tabella a cui mi collego
            parentColumns = ["id"], //la colonna di categoria da guardare.
            childColumns = ["categoriaId"], //la colonna di password che contiene quell'id.
            onDelete = ForeignKey.SET_NULL //se cancello una categoria, le sue password restano e il loro categoriaId diventa null.
        )
    ],
    indices = [Index("categoriaId")] //Rende più veloce la ricerca per categoria. Se clicco una categoria, mi fa vedere più velocemente le password salvate in quella categoria.
)
data class PasswordEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nome: String, //nome del servizio
    val email: String,
    val sito: String?, //sito web
    val passwordCifrata: String,
    val vettoreCifratura: String, //valore casuale, diverso a ogni salvataggio che serve per decifrarla
    val categoriaId: Int?
)
