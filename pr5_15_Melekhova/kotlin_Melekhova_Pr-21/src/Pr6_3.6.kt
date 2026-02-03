import java.lang.NumberFormatException
fun main()
{
    try {
        var s1: Double
        print("Введите кол-во денег 1 сестры: ")
        s1 = readln()!!.toDouble()
        var s2: Double
        print("Введите кол-во денег 2 сестры: ")
        s2 = readln()!!.toDouble()
        if (s1<0 || s2<0)
        {
            println("Не может быть отрицательным")
        }
        var s3: Double
        s3 = (s1+s2)/2.0

        if (s1>s2)
        {
            s2 = s1-s3
            println("Надо выплатить 2 сестре $s2 денег")
        }
        else
        {
            s1 = s2-s3
            println("Надо выплатить 1 сестре $s1 денег")
        }


    }
catch (e: NumberFormatException)
{
    println("Ошибка ввода данных")
}
}