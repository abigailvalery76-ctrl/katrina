fun main(args: Array<String>) {
    var myarr=arrayOf("Kenya","Congo","Ethiopia","Tanzania","Seychelles")
    println("I was born in ${myarr[0]}")

    var mynum=arrayOf(17,26,35,76,10,7)
    println(mynum)

// range in kotlin
   println("Number range")
   for (num in 5..80){
       print(num)
    }


    println("Character range :")
    for (chr in 'a'..'z') {
        print(chr)
    }
}