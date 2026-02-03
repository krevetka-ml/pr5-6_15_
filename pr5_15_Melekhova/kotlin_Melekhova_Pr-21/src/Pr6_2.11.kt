import java.lang.NumberFormatException
fun main()
{
    try
    {
        var x: Int
        print("Введите трехзначное число: ")
        x = readln()!!.toInt()
        val l = x % 10
        if (x>=100 && x<=999) {
            if (l%2==0) {
                println("Последняя цифра в числе четная")
            } else {
                println("Последняя цифра в числе нечетная")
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

