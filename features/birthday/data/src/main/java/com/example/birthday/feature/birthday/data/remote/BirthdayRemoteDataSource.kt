package com.example.birthday.feature.birthday.data.remote

import com.example.birthday.feature.birthday.data.remote.dto.BirthdayResponseDto
import com.example.birthday.feature.birthday.domain.entities.ConnectionConfig
import com.example.birthday.feature.birthday.domain.entities.toWebSocketUrl
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import javax.inject.Inject
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

internal class BirthdayRemoteDataSource @Inject constructor(
    private val client: OkHttpClient,
    private val json: Json
) {

    suspend fun fetchBirthdayInfo(config: ConnectionConfig): BirthdayResponseDto? {
        return suspendCancellableCoroutine { continuation ->
            val request = Request.Builder()
                .url(config.toWebSocketUrl())
                .build()

            val listener = object : WebSocketListener() {
                override fun onOpen(webSocket: WebSocket, response: Response) {
                    webSocket.send(BirthdayProtocol.HANDSHAKE)
                }

                override fun onMessage(webSocket: WebSocket, text: String) {
                    try {
                        if (text.trim() == "null") {
                            continuation.resume(null)
                        } else {
                            val dto = json.decodeFromString<BirthdayResponseDto>(text)
                            continuation.resume(dto)
                        }
                    } catch (e: Exception) {
                        continuation.resumeWithException(e)
                    } finally {
                        webSocket.close(1000, null)
                    }
                }

                override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                    if (continuation.isActive) {
                        continuation.resumeWithException(t)
                    }
                }

                override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
                    if (continuation.isActive) {
                        continuation.resume(null)
                    }
                }
            }

            val webSocket = client.newWebSocket(request, listener)

            continuation.invokeOnCancellation {
                webSocket.cancel()
            }
        }
    }

}