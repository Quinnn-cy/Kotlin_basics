fun main(args: Array<String>) {
    println("Enter your name : ")
    val name = readlnOrNull()
    println("Hello $name")

    println("Enter first number:")
    val num1=readln().toDouble()
    println("Hello $num1")

    println("Enter Second number:")
    val num2=readln().toDouble()
    println("Hello $num2")
   println("The sum of $num1 and $num2 is ${num1+num2}")
   println("The product of $num1 and $num2 is ${num1*num2}")
   println("The difference of $num1 and $num2 is ${num1-num2}")
   println("The quotient of $num1 and $num2 is ${num1/num2}")
   println("The modulus of $num1 and $num2 is ${num1%num2}")


}