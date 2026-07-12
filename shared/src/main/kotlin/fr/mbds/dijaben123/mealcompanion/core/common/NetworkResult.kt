package fr.mbds.dijaben123.mealcompanion.core.common

// Le Repository ne renvoie jamais une Response<T> Retrofit brute ni ne laisse
// fuir d'exception : tout passe par ce type, que le ViewModel peut traiter
// avec un `when` exhaustif.
sealed interface NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>
    data class Error(val message: String, val cause: Throwable? = null) : NetworkResult<Nothing>
}
