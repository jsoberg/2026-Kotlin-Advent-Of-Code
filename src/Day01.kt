// https://adventofcode.com/2026/day/1
fun main() {
    val input = readInput(day = 1)
    println("Part 1: ${Day01.Part1.calculate3MostCommonIdsProduct(input)}")
    println("Part 2: ${Day01.Part2.calculate3LeastCommonIdsProduct(input)}")
}

private object Day01 {

    object Part1 {
        fun calculate3MostCommonIdsProduct(ids: List<String>): Long {
            val topIds = ids.groupBy { it }
                .mapValues { entry -> entry.value.size }
                .toList()
                .sortedByDescending { (_, idCount) -> idCount }
                .map { (id, _) -> id.toLong() }
                .take(3)
            return topIds.reduce { acc, id -> acc * id }
        }
    }

    object Part2 {
        fun calculate3LeastCommonIdsProduct(ids: List<String>): Long {
            val bottomIds = ids.groupBy { it }
                .mapValues { entry -> entry.value.size }
                .toList()
                .sortedBy { (_, idCount) -> idCount }
                .map { (id, _) -> id.toLong() }
                .take(3)
            return bottomIds.reduce { acc, id -> acc * id }
        }
    }

}