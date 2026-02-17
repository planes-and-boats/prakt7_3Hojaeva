fun main() {
    try {
        print("введите значение k: ")
        var k = readln()!!.toDouble()
        print("введите значение b: ")
        var b = readln()!!.toDouble()
        print("введите значение c: ")
        var c = readln()!!.toDouble()
        print("введите значение d: ")
        var d = readln()!!.toDouble()
        when {
            k == c && b == d -> println("Прямые совпадают, точек пересечения бесконечно много")
            k == c -> println("Прямые параллельны, точек пересечения нет")
            else -> {
                var x = (d - b) / (k - c)
                var y = k * x + b
                println("Точка пересечения одна, ее координаты:" +
                        "\nx = ${"%.2f".format(x)}" +
                        "\ny = ${"%.2f".format(y)}")
            }
        }
    } catch (e: NumberFormatException) {
        println("неверный формат данных")
    }
}