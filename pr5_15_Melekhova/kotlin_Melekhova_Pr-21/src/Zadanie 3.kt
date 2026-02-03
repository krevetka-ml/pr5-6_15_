import java.lang.NumberFormatException
fun main()
{
    try
    {
        var age: Int
        print("Введите возраст: ")
        age = readln()!!.toInt()
        if (age < 0)
        {
            println("Возраст не может быть отрицательным")
        }
        else if (age > 120)
        {
            println("Возраст не может быть больше 120")
        }
        else
        {
            when (age)
            {
                in 0..2 -> println("младенец")
                in 3..12 -> println("ребенок")
                in 13..19 -> println("подросток")
                in 20..64 -> println("взрослый")
                else -> println("пожилой")
            }
        }
    }
    catch (e: NumberFormatException)
    {
        println("Ошибка ввода данных")
    }
}


