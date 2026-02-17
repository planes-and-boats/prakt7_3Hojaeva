fun main() {
    try {
        var num: Int
        do {
            print("введите четырехзначное число: ")
            num = readln()!!.toInt()
        } while (num <= 1000)
        var result = (num % 10) * (num / 10 % 10) * (num / 100 % 10) * (num / 1000)
        println("Произведение цифр числа: $result")
    } catch (e: NumberFormatException) {
        println("неверный формат данных")
    }
}