open class Mzazi{
    val dad="likes watching football"
    val mum="likes going shopping"
}
class Boy:Mzazi(){
    fun boys(){
        println("The boy $dad")
    }
}
class Girl:Mzazi(){
    fun girls(){
        println("The girl $mum")
    }

}

fun main(args: Array<String>) {
    val boy1=Boy()
    boy1.boys()

    val girl1=Girl()
    girl1.girls()
}