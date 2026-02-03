import java.lang.NumberFormatException
fun main()
{
    try
    {
        var x:Double
        print("Введите кол-во денег: ")
        x = readln()!!.toDouble()
        var y:Int
        print("Введите кол-во денег: ")
        y = readln()!!.toInt()
        var n1: Double
        print("Введите стоимость в 1 путевке: ")
        n1 = readln()!!.toDouble()
        var n2: Double
        print("Введите стоимость во 2 путевке: ")
        n2 = readln()!!.toDouble()
        var n3: Double
        print("Введите стоимость в 3 путевке: ")
        n3= readln()!!.toDouble()
        var d1:Int
        print("Введите кол-во дней в 1 путевке: ")
        d1 = readln()!!.toInt()
        var d2:Int
        print("Введите кол-во дней в 2 путевке: ")
        d2 = readln()!!.toInt()
        var d3:Int
        print("Введите кол-во дней в 3 путевке: ")
        d3 = readln()!!.toInt()

        if (x<0 || y<0 || n1<0 || n2<0 || n3<0 || d1<0 ||d2<0 || d3<0)
        {
            println("Не может быть отрицательным числом");
        }
        else if (n1<=x && d1 <= y)
        {
            println("Турист может себе позволить 1 путевку")
        }
        else if (n2<=x && d2 <= y)
        {
            println("Турист может себе позволить 2 путевку")
        }
        else if (n3<=x && d3 <= y)
        {
            println("Турист может себе позволить 3 путевку")
        }
        else
        {
            println("Турист не может себе позволить ни одну из путевок")
        }
    }
    catch (e: NumberFormatException)
    {
        println("Ошибка ввода данных")
    }
}