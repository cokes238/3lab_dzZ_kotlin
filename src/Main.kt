import kotlin.random.Random

fun main() {


    //2
    print("Введите строку: ")
    val text = readln()
    val vowels = "аеёиоуыэюяАЕЁИОУЫЭЮЯ"
    val count = text.count { it in vowels }
    println("Количество гласных: $count")


}
