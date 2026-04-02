fun createMutableList(): MutableList<Int> {
    val list = mutableListOf(1, 2)  // створюємо змінний список із 1 та 2
    list.add(3)                     // додаємо число 3
    return list
}