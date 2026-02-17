fun main() {
    try {
        var r: Double
        var h: Double
        do {
            print("введите радиус основания цилиндра (> 0): ")
            r = readln()!!.toDouble()
            print("введите высоту цилиндра (> 0): ")
            h = readln()!!.toDouble()
        } while (r <= 0 && h <= 0)
        var V = Math.PI * r * r * h
        println("Объем цилиндра: ${"%.2f".format(V)}")
    }
    catch(e:NumberFormatException) {
        println("неверный формат данных")
    }
}
