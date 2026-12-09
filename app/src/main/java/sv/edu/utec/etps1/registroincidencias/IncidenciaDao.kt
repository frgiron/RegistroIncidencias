package sv.edu.utec.etps1.registroincidencias

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
@JvmSuppressWildcards
interface IncidenciaDao {
    @Query("SELECT * FROM incidencias")
    fun obtenerIncidencias(): Flow<List<IncidenciaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarIncidencia(incidencia: IncidenciaEntity): Long
}
