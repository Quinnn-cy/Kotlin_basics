fun main(args: Array<String>) {
    val cars=arrayOf("Mazda","Toyota","Mercedes","Range Rover")
    cars[2]="subaru"
    for(car in cars){
        println(car)
    }

    println("My dream car is ${cars[2]}")
    println(cars[2])

    val mynumbers=arrayOf(6,88,999,-8,76)
    println(mynumbers[3])
    for (i in mynumbers){
        println(i)
    }
}