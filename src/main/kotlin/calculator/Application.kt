package calculator
import camp.nextstep.edu.missionutils.Console

fun main() {
    // TODO: 프로그램 구현
    println("덧셈할 문자열을 입력해 주세요.")
    val input = Console.readLine()
    val addSplit = AddSplit()
    val numbers = addSplit.getNumbers(input)
    println(numbers.sumOf { it.toInt() })
}

class AddSplit {
    private val regex = """//(.)\\n(.*)""".toRegex()

    fun getNumbers(input : String): List<String> {
        val matchResult = regex.find(input)
        return if (matchResult != null) {
            val delimiter = matchResult.groupValues[1]
            val numbersPart = matchResult.groupValues[2]
            numbersPart.split(delimiter, ",", ":")
        } else {
            input.split(",", ":")
        }
    }
}