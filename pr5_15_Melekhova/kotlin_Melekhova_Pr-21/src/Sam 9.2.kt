import java.lang.NumberFormatException
fun main()
{
    try
    {
        var x: Int
        print("Введите трехзначное число: ")
        x = readln()!!.toInt()
        val f = x / 100
        val l = x % 10
        if (x>=100 && x<=999) {
            if (l == f) {
                println("Первая и последняя цифра в числе одинаковые")
            } else {
                println("Первая и последняя цифра в числе различны")
            }
        }
        else
        {
            println("Число должно быть трехзначным")
        }

    }
    catch (e: NumberFormatException)
    {
        println("Ошибка ввода данных")
    }
}

