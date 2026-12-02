import Day02.Waypoint.*
import kotlin.math.abs

// https://adventofcode.com/2026/day/2
fun main() {
    val input = readInput(day = 2)
    val waypoints = Day02.parseWaypoints(input)
    println("Part 1: ${Day02.Part1.calculateWaypointDistance(waypoints)}")
    println("Part 2: ${Day02.Part2.calculateMaxWaypointDistance(waypoints)}")
}

private object Day02 {

    object Part1 {
        fun calculateWaypointDistance(waypoints: List<Waypoint>): Long {
            // Always start at Red
            var currentWaypoint = Red
            return waypoints.fold(0L) { acc, next ->
                val distance = currentWaypoint.distanceTo(next)
                currentWaypoint = next
                acc + distance
            }
        }
    }

    object Part2 {
        fun calculateMaxWaypointDistance(waypoints: List<Waypoint>): Long {
            val sortedWaypointsForMaxDistance = waypoints.sortedByDescending { it.distanceFromRed }
            return Part1.calculateWaypointDistance(sortedWaypointsForMaxDistance)
        }
    }

    fun parseWaypoints(input: List<String>): List<Waypoint> {
        val line = input.first()
        return line.map { char ->
            when (char) {
                Red.character -> Red
                Orange.character -> Orange
                Yellow.character -> Yellow
                Green.character -> Green
                Blue.character -> Blue
                Violet.character -> Violet
                else -> error("Unexpected waypoint color: $char")
            }
        }
    }

    enum class Waypoint(val character: Char, val distanceFromRed: Int) {
        Red('r', 6),
        Orange('o', 1),
        Yellow('y', 2),
        Green('g', 3),
        Blue('b', 4),
        Violet('v', 5);

        fun distanceTo(other: Waypoint): Int {
            return if (this == other) {
                6
            } else {
                var steps = 1
                var current = Waypoint.entries[(ordinal + 1) % Waypoint.entries.size]
                while (current != other) {
                    steps++
                    current = Waypoint.entries[(current.ordinal + 1) % Waypoint.entries.size]
                }
                steps
            }
        }
    }
}