fun main() {
    try {

        print("введите радикс круга: ")
        val r = readln()!!.toDouble()
        print("введите координат x: ")
        var x = readln()!!.toDouble()
        print("введите координат y: ")
        var y = readln()!!.toDouble()
        print("Точка кругу: ")
        when {
            Math.pow(x, 2.0) + Math.pow(y, 2.0) <= Math.pow(r, 2.0) -> println("Принадлежит")
            else -> println("Непринадлежит")
        }
    } catch (e: NumberFormatException) {
        println("неверный формат данных")
    }
}