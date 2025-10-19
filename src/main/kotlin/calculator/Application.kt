package calculator
import camp.nextstep.edu.missionutils.Console

fun main() {
    println("덧셈할 문자열을 입력해 주세요.")
    val input = Console.readLine() ?: ""
    val addSplit = AddSplit()
    val discrimination = Discrimination()
    val numbers = addSplit.getNumbers(input)
    discrimination.discriminate(numbers)
}

// 구분자 구분하기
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

// 판별하기
class Discrimination {
    fun discriminate(numbers: List<String>) {
        val filtered = numbers.filter { it.isNotBlank() }
        if (filtered.isEmpty()) {
            println("결과 : 0")
            return
        }

        var sum = 0
        for (number in filtered) {
            val num = number.toInt()
            if (num < 0) {
                throw IllegalArgumentException("음수는 사용할 수 없습니다.")
            }
            sum += num
        }
        println("결과 : $sum")
    }
}