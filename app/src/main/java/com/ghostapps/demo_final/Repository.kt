package com.ghostapps.demo_final

import androidx.lifecycle.LiveData
import com.forkeye.invo.data.local.db.AppDatabase
import com.forkeye.invo.data.local.db.entities.*
import com.forkeye.invo.data.remote.ApiService
import com.forkeye.invo.data.remote.entity.DefaultDropOffEntity
import com.forkeye.invo.data.remote.entity.InsideDropOffEntity
import com.forkeye.invo.data.remote.entity.TruckShippingEntity
import com.forkeye.invo.data.remote.entity.TruckTransitEntity
import com.forkeye.invo.data.remote.entity.UniqueBatchMaterial
import com.forkeye.invo.data.remote.entity.ValidateRTKLocEntity
import com.forkeye.invo.data.remote.response.RTKLocResponse
import com.forkeye.invo.ui.SLP.SLPAPISERVICE.ApiListResponse
import com.forkeye.invo.ui.SLP.SLPAPISERVICE.HuItemDto
import com.forkeye.invo.ui.SLP.SLPAPISERVICE.SLpStagePalletRequest
import com.forkeye.invo.ui.SLP.SLPAPISERVICE.SlpApiService
import com.forkeye.invo.ui.SLP.SLPAPISERVICE.SlpItemPalletRequest
import com.forkeye.invo.ui.SLP.SLPAPISERVICE.SlpItemsResponse
import com.forkeye.invo.ui.SLP.SLPAPISERVICE.SlpLineItemRequest
import com.forkeye.invo.ui.SLP.SLPAPISERVICE.SlpListRequest
import com.forkeye.invo.ui.SLP.SLPAPISERVICE.SlpPalletDetailResponse
import com.forkeye.invo.ui.SLP.SLPAPISERVICE.SlpResponse
import com.forkeye.invo.ui.SLP.SLPAPISERVICE.SlpShipPalletRequest
import com.forkeye.invo.ui.SLP.SLPAPISERVICE.SlpShipPalletResponse
import com.forkeye.invo.ui.SLP.SLPAPISERVICE.SlpStageResponse
import com.forkeye.invo.ui.SLP.SLPAPISERVICE.SlpSummaryResponse
import com.forkeye.invo.ui.SLP.slpmap.SlpRadiusSearchRequest
import com.forkeye.invo.ui.SLP.slpmap.SlpRadiusSearchResponse
import org.json.JSONObject


class Repository (private val apiService: ApiService) {
        suspend fun getNews() = apiService.searchPallet()
}