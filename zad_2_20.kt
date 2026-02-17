fun main() {
    try {
        print("Введите значение x: ")
        var x = readln()!!.toDouble()
        print("Введите букву графика: ")
        var graf = readln()
        print("Значения функций при данном значении x: ")
            when (graf)
        {
            "а" -> {
                var y = when {
                    x >= -1 && x <= 1 -> Math.sqrt(1 - x * x)
                    x > 1 -> x - 1.0
                    else -> 0.0
                }
                println("${"%.2f".format(y)}")
            }
            "б" -> {
                var y = when {
                    x <= 0 -> x + 1
                    x > 0 && x <= 3 -> 1.0
                    x > 3 && x <= 4 -> -x + 4
                    else -> 0.0
                }
                println("${"%.2f".format(y)}")
            }
            "в" -> {
                var y = when {
                    x <= 0 -> x + 1
                    x > 0 && x <= 1 -> -x + 1
                    x > 1 && x <= 3 -> 0.5 * x - 0.5
                    else -> 1.0
                }
                println("${"%.2f".format(y)}")
            }
            "г" -> {
                var y = when {
                    x >= -1 && x <= 0 -> Math.sqrt(1 - x * x)
                    x > 0 && x <= 2 -> 1.0
                    x > 2 -> x - 1
                    else -> 0.0
                }
                println("${"%.2f".format(y)}")
            }
            else -> println("такого графика нет")
        }
    } catch (e: NumberFormatException) {
        println("неверный формат данных")
    }
}