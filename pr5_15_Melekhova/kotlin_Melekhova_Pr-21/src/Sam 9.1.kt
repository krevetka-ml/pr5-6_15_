import java.lang.NumberFormatException
import kotlin.math.pow
fun main()
{
    try
    {
        var x: Double
        print("Введите x: ")
        x = readln()!!.toDouble()
        val rez: Double
        rez = 45 * x.pow(2.0) + 5
        val rez1: Double
        rez1 = (5 * x) / (10 * x.pow(2.0) + 1)
        when(x) {
            in 3.5..1000000.0 -> println(rez)
            in -1000000.0..3.0 -> println(rez1)
            }

    }
    catch (e: NumberFormatException)
    {
        println("Ошибка ввода данных")
    }
}

