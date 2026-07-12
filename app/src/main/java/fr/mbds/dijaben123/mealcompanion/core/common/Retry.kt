package fr.mbds.dijaben123.mealcompanion.core.common

import kotlinx.coroutines.delay
import java.io.IOException

// Cas C : le retry vit côté Repository, pas côté ViewModel — celui-ci ne sait
// jamais qu'il y a eu plusieurs tentatives. Seules les IOException (coupure
// réseau ponctuelle) sont retentées ; une HttpException (ex. 404) est une
// réponse valide du serveur, pas la peine de réessayer la même requête.
suspend fun <T> retryIO(
    times: Int = 3,
    initialDelay: Long = 300,
    factor: Double = 3.0,
    block: suspend () -> T
): T {
    var currentDelay = initialDelay
    repeat(times - 1) {
        try {
            return block()
        } catch (e: IOException) {
            delay(currentDelay)
            currentDelay = (currentDelay * factor).toLong()
        }
    }
    return block() // dernière tentative : une exception ici remonte à safeCall
}
