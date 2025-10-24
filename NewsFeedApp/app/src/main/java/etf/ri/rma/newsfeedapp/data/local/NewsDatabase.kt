package etf.ri.rma.newsfeedapp.data.local
/*
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import etf.ri.rma.newsfeedapp.data.SavedNewsDAO
import etf.ri.rma.newsfeedapp.data.local.entity.NewsEntity
import etf.ri.rma.newsfeedapp.data.local.entity.NewsTagsCrossRef
import etf.ri.rma.newsfeedapp.data.local.entity.TagEntity

// 4. NewsDatabase

@Database(
    entities = [ NewsEntity::class, TagEntity::class, NewsTagsCrossRef::class ],
    version = 1,
    exportSchema = false
)
abstract class NewsDatabase : RoomDatabase() {
    abstract fun savedNewsDAO(): SavedNewsDAO

    companion object {
        @Volatile private var INSTANCE: NewsDatabase? = null

        fun getInstance(context: Context): NewsDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    NewsDatabase::class.java,
                    "news-db"
                ).build().also { INSTANCE = it }
            }
    }
}*/
