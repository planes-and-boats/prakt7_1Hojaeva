fun main() {
    try {
    print("Введите номер первого известного члена арифметической прогрессии: ")
    val N = readLine()!!.toDouble()
    print("Введите его значение: ")
    val num1 = readLine()!!.toDouble()
    print("Введите номер второго известного члена арифметической прогрессии: ")
    val M = readLine()!!.toDouble()
    print("Введите его значение: ")
    val num2 = readLine()!!.toDouble()
    while(N < M || (num1 <= 0 || num2 <= 0)) {
        println("Первый номер должен быть больше второго и числа должны быть положительными!")
        print("Введите номер первого известного члена арифметической прогрессии: ")
        val N = readLine()!!.toDouble()
        print("Введите его значение: ")
        val num1 = readLine()!!.toDouble()
        print("Введите номер второго известного члена арифметической прогрессии: ")
        val M = readLine()!!.toDouble()
        print("Введите его значение: ")
        val num2 = readLine()!!.toDouble()
    }
    val d = (num1 - num2) / (N - M)
    val count = N - M + 1
    val sum = (num1 + num2) * count / 2
    println("Сумма членов с номерами от $M до $N: %.2f".format(sum))
    } catch (e:NumberFormatException) {
        println("неверный формат данных")
    }
}