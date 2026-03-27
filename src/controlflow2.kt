fun main(args: Array<String>) {
    println("Enter marks:")
    val marks=readln().toInt()
    if (marks in 80..100){
        println("You got an A")
    }
    else if (marks in 60..79){
        println("You got a B")
    }
    else if (marks in 50..59){
        println("you got a C")
    }
    else{
        println("You fail!!!")
    }
}