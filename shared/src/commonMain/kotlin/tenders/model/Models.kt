package tenders.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PaginatedResponse<T>(
    @SerialName("page_count") val pageCount: Int? = null,
    @SerialName("page_number") val pageNumber: Int? = null,
    @SerialName("page_size") val pageSize: Int? = null,
    @SerialName("total") val total: Int? = null,
    val data: List<T> = emptyList()
)

@Serializable
data class TenderSummary(
    val id: Int,
    val date: String? = null,
    val title: String? = null,
    val description: String? = null
)

typealias TenderDetail = TenderSummary // detail includes at least these fields
