import java.lang.NumberFormatException
import kotlin.math.pow

fun main() {
    try{
    var num1: Double
    print("Введите 1 число: ")
    num1 = readln()!!.toDouble()
    var num2: Double
    print("Введите 2 число: ")
    num2 = readln()!!.toDouble()
    if (num1==num2)
    {
        num1 = num1.pow(3.0)
        println("Числа равны, 1 число возвели в 3 степень => $num1");
    }
    else if (num1>num2)
    {
        num1=num1+1
        println("1 число больше, прибавили 1 => $num1");
    }
    else
    {
        num2=num2+1
        println("2 число больше, прибавили 1 => $num2");
    }
    }
    catch (e:NumberFormatException){
        println("Ошибка ввода данных")}
}


