package etf.ri.rma.newsfeedapp.screen

// Globalna mapa za prikaz/konverziju
val categoryDisplayMap = mapOf(
    "Sve" to "Sve",
    "politics" to "Politika",
    "sports" to "Sport",
    "science" to "Nauka",
    "tech" to "Tehnologija",
    "fashion" to "Moda",
    "general" to "Općenito",
    "business" to "Biznis",
    "health" to "Zdravlje",
    "entertainment" to "Zabava",
    "food" to "Hrana",
    "travel" to "Putovanje"
)

fun getDisplayCategory(apiValue: String): String =
    categoryDisplayMap[apiValue] ?: "Sve"

fun getApiCategory(displayName: String): String =
    categoryDisplayMap.entries.firstOrNull { it.value == displayName }?.key ?: "Sve"