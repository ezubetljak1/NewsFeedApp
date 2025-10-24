package etf.ri.rma.newsfeedapp.data.local.entity

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Junction
import androidx.room.Relation

@Entity(
    tableName = "NewsTags",
    primaryKeys = ["newsId", "tagId"],
    indices = [Index("tagId")]
)
data class NewsTagsCrossRef(
    val newsId: Int,
    val tagId: Int
)

data class NewsWithTags(
    @Embedded val news: NewsEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            value = NewsTagsCrossRef::class,
            parentColumn = "newsId",
            entityColumn = "tagId"
        )
    )
    val tags: List<TagEntity>
)