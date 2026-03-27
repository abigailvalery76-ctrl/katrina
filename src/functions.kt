fun james(){
      println("This is a function")
}
fun main(args: Array<String>) {
    james()
    james()
    emobstud(name="Dannie", age=25, Course="FullStack")
}
fun emobstud(name: String, age: Int, Course:String){
    println("Student name $name age $age course $Course")
}