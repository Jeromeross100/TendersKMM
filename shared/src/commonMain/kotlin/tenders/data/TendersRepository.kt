package tenders.data

import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import tenders.api.TendersApi
import tenders.model.PaginatedResponse
import tenders.model.TenderDetail
import tenders.model.TenderSummary

class TendersRepository(private val api: TendersApi) {

    suspend fun list(page: Int): PaginatedResponse<TenderSummary> =
        api.listTenders(page)

    suspend fun detail(id: Int): TenderDetail =
        api.getTender(id)

    /**
     * Helper used only for quick demo in the Android UI.
     * Serializes the tenders list response into a JSON string.
     */
    suspend fun getTendersRawJson(page: Int = 1): String {
        val response = api.listTenders(page)
        val json = Json { prettyPrint = true }
        return json.encodeToString(response)
    }
}
