package tenders.api

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import tenders.model.PaginatedResponse
import tenders.model.TenderDetail
import tenders.model.TenderSummary

class TendersApiImpl(
    private val client: HttpClient
) : TendersApi {

    private val base = "https://tenders.guru/api/pl"

    override suspend fun listTenders(page: Int): PaginatedResponse<TenderSummary> =
        client.get("$base/tenders") {
            parameter("page", page)
        }.body()

    override suspend fun getTender(id: Int): TenderDetail =
        client.get("$base/tenders/$id").body()
}
