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
//    val b = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#\$%^&*"
//    val dlin = Random.nextInt(8, 17)
//    val password = (1..dlin).map { b.random() }.joinToString("")
//    println("Сгенерированный пароль: $password")

    //5
//    print("Введите ваше имя: ")
//    val name = readln()
//    val answers = mutableListOf<String>()
//    for (i in 1..3) {
//        print("Введите ответ $i: ")
//        answers.add(readln())
//    }
//    val reviews = listOf("Ты крутой!", "Хорошая работа!", "Отличный результат!", "Так держать!")
//    println("Имя: $name")
//    println("Ответы: ${answers.joinToString()}")
//    println("Отзыв: ${reviews.random()}")

    //6
//    print("Введите N: ")
//    val num = readln().toInt()
//    val sum = (1..num).sum()
//    println(sum)
    //7
//    for (i in 1..10) {
//        val kub = Random.nextInt(1, 7)
//        println("Бросок $i: $kub")}
    //8
//    val kazik = List(3) { Random.nextInt(0, 6) }
//    println(kazik)
//    if (kazik.distinct().size == 1) {
//        println("Джекпот!")
//    }

    //9
//    var goldanenabalike = Random.nextInt(100, 1001)
//    var day = 1
//    while (goldanenabalike > 0) {
//        val minus = Random.nextInt(10, 101)
//        goldanenabalike -= minus
//        if (goldanenabalike < 0) goldanenabalike = 0
//        println("День $day: снято $minus, остаток = $goldanenabalike")
//        day++
//
//    }

    //10
    val days = listOf("Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Вс")
    val temps = days.map { it to Random.nextInt(-10, 31) }
    for ((dayName, temp) in temps) {
        println("$dayName: $temp°C")
    }
    println("Дни с температурой ниже 0: ${temps.filter { it.second < 0 }.map { it.first }}")


}
