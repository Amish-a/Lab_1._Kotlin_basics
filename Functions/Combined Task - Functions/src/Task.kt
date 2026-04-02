// TODO: 1. Оголосіть single-expression функцію formatUser з параметрами за замовчуванням
fun formatUser(
    login: String,
    domain: String = "example.com",
    isActive: Boolean = true
) = "[$login@$domain] - Active: $isActive"

fun testUser(): String {
    return formatUser("admin", isActive = false)
}