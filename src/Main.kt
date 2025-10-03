import kotlin.random.Random

fun main() {


    //2
//    print("Введите строку: ")
//    val text = readln()
//    val vowels = "аеёиоуыэюяАЕЁИОУЫЭЮЯ"
//    val count = text.count { it in vowels }
//    println("Количество гласных: $count")

    //3
//    print("Введите N: ")
//    val n = readln().toInt()
//    for (i in n downTo 1)
//    {
//        print("$i ")
//    }
//    println()

    //4
    val b = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#\$%^&*"
    val dlin = Random.nextInt(8, 17)
    val password = (1..dlin).map { b.random() }.joinToString("")
    println("Сгенерированный пароль: $password")


}
