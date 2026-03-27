fun main(args: Array<String>) {

    print("Enter marks: ")
    val marks=readln().toInt()

    if (marks in 80..<100){
    println("Exceeding expectations")
    }
    else if (marks in 60..<80){
        println("Meeting expectations")
    }
    else if (marks in 40..50){
        println("Average expectations")
    }
    else if (marks in 15..30){
        println("Below expectations")
    }
    else if (marks in 0..14){
        println("Fail")
    }
}