fun main() {
    try {
        print("Введите значение x: ")
        val x = readln()!!.toDouble()
        while (Math.sin(x) == 0.0) {
            print("Ошибка: деления на 0! Введите другое значение x: ")
            val x = readln()!!.toDouble()
        }
        val result = (Math.cos(x) / Math.sin(x)) - Math.sin(Math.sqrt(x * x + 1))
        println("Результат: ${"%.2f".format(result)}")
    } catch (e:NumberFormatException) {
        println("неверный формат данных")
    }
}