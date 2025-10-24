package etf.ri.rma.newsfeedapp.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "News",     indices = [Index(value = ["uuid"], unique = true)])
data class NewsEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val uuid: String,
    @ColumnInfo val title: String,
    @ColumnInfo val snippet: String,
    @ColumnInfo val imageUrl: String?,
    @ColumnInfo val publishedDate: Long,
    @ColumnInfo val category: String,
    @ColumnInfo val source: String
)


