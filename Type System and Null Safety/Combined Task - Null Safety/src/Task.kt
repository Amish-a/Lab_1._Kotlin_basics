fun generateGreeting(name: String?): String {
    // TODO: Обробіть null та порожній рядок. Значення за замовчуванням - "Guest".
    // Поверніть рядок формату "Welcome, Name!"
    val displayName = name?.takeIf { it.isNotEmpty() } ?: "Guest"
    return "Welcome, $displayName!"
}