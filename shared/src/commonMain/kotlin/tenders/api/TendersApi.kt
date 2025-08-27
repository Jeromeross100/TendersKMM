package tenders.api

import tenders.model.PaginatedResponse
import tenders.model.TenderDetail
import tenders.model.TenderSummary

interface TendersApi {
    suspend fun listTenders(page: Int = 1): PaginatedResponse<TenderSummary>
    suspend fun getTender(id: Int): TenderDetail
}
