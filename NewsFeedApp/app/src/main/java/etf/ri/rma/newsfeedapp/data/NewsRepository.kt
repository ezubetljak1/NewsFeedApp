package etf.ri.rma.newsfeedapp.data

import etf.ri.rma.newsfeedapp.data.network.NewsDAO

object NewsRepository{
    internal lateinit var localDao: SavedNewsDAO
    lateinit var newsDao: NewsDAO


    fun init(savedNewsDAO: SavedNewsDAO, newsDAO: NewsDAO){
        localDao = savedNewsDAO
        newsDao = newsDAO
    }

}