package etf.ri.rma.newsfeedapp.data

import etf.ri.rma.newsfeedapp.data.network.ImagaDAO

object ImageRepository {
    val imageDao = ImagaDAO(RetrofitClient.imageApi)
}