fun main(args: Array<String>) {
//    create a script that checks the largest number in three values

    print("Enter number1: ")
    val num1=readln().toInt()
    print("Enter number2: ")
    val num2=readln().toInt()
    print("Enter number3: ")
    val num3=readln().toInt()

    if (num1>num2 && num2>num3 && num3>num1){
        println("Largest number")
    }
}