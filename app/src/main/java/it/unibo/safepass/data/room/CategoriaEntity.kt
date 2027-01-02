package it.unibo.safepass.data.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categoria")
data class CategoriaEntity(
    @PrimaryKey(autoGenerate = true) //assegna ID automatici alle istanze di entità
    val id: Int = 0,
    val nome: String //la colonna con il nome del gruppo.
)
