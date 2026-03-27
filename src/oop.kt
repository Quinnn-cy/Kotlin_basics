class Person(val  jina: String, var age: Int){
    fun introduce(){
        println("Hi, my name is $jina and I am $age years old")
    }
}

fun main(args: Array<String>) {
    val myobject=Person("Jane", 25)
    myobject.introduce()
    val myobject2 = Person("John", 35)
    myobject2.introduce()
}