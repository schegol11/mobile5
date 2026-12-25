//Вариант 20
// 1. List

// fun sumLists(a: List<Int>, b: List<Int>): List<Int> {
//     return a.zip(b) { x, y -> x + y }
// }

// fun main() {
//     println("Введите первый список через пробел:")
//     val a = readLine()!!.split(" ").map { it.toInt() }

//     println("Введите второй список через пробел:")
//     val b = readLine()!!.split(" ").map { it.toInt() }

//     println("Результат: ${sumLists(a, b)}")
// }



// 2. Set

// fun main() {
//     val students = setOf("Tom", "Bob", "Sam")
//     val employees = setOf("Tom", "Bob", "Alex", "Mike")

//     val all = students union employees
//     val both = students intersect employees
//     val onlyStudents = students subtract employees
//     val onlyOne = all subtract both

//     println("Все люди: $all")
//     println("Учатся и работают: $both")
//     println("Только учатся: $onlyStudents")
//     println("Только учатся или только работают: $onlyOne")
// }



// 3. Map

// fun main() {
//     val products = mapOf(
//         "Яблоки" to Pair(90, 25),
//         "Бананы" to Pair(120, 30),
//         "Картофель" to Pair(40, 100),
//         "Морковь" to Pair(50, 5),
//         "Лук" to Pair(100, 10)
//     )

//     for ((name, info) in products) {
//         val price = info.first
//         val amount = info.second

//         if (price <= 100 && amount >= 10) {
//             println("$name: $price руб., остаток $amount кг")
//         }
//     }
// }
