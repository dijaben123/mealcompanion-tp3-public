package fr.mbds.dijaben123.mealcompanion.core.common

import retrofit2.HttpException
import java.io.IOException

// Le Repository ne renvoie jamais une Response<T> Retrofit brute ni ne laisse
// fuir d'exception : tout passe par ce type, que le ViewModel peut traiter
// avec un `when` exhaustif.
sealed interface NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>
    data class Error(val message: String, val cause: Throwable? = null) : NetworkResult<Nothing>
}

suspend inline fun <T> safeCall(crossinline block: suspend () -> T): NetworkResult<T> =
    try {
        NetworkResult.Success(block())
    } catch (e: IOException) {
        NetworkResult.Error("Pas de connexion", e)
    } catch (e: HttpException) {
        NetworkResult.Error("Erreur ${e.code()}", e)
    } catch (e: Throwable) {
        NetworkResult.Error(e.message ?: "Erreur inconnue", e)
    }
