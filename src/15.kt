fun main() {
    try {
        print("Введите значение A: ")
        val A = readLine()!!.toDouble()
        print("Введите значение B: ")
        val B = readLine()!!.toDouble()
        print("Введите значение C: ")
        val C = readLine()!!.toDouble()
        print("Введите координаты p: ")
        val p = readLine()!!.toDouble()
        print("Введите координаты q: ")
        val q = readLine()!!.toDouble()
        while (Math.sqrt(A * A + B * B) == 0.0) {
            println("Ошибка: деление на 0! Попробуйте ввести другие значения")
            print("Введите значение A: ")
            val A = readLine()!!.toDouble()
            print("Введите значение B: ")
            val B = readLine()!!.toDouble()
            print("Введите значение C: ")
            val C = readLine()!!.toDouble()
            print("Введите координаты p: ")
            val p = readLine()!!.toDouble()
            print("Введите координаты q: ")
            val q = readLine()!!.toDouble()
        }
        val S = Math.abs(A * p + B * q + C) / Math.sqrt(A * A + B * B)
        println("Расстояние от точки с координатами ($p; $q) до прямой: ${"%.2f".format(S)}")
    } catch (e:NumberFormatException) {
        println("неверный формат данных")
    }
}