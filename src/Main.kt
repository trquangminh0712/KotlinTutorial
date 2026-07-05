fun main() {
    //println("Hello World!")
    //println((3+3).toString() + "vnd")
    println("MaiPhuTan")//ten cua Phu Tan
    /*mieu ta dac diem
    Mai Phu Tan*/
    println("beo")

    //variable
    val birthYear = 2008
    var grade = "12D1"
   grade="12A1"
    val name = "TranQuangMinh"
    println(name + " sinh nam " +birthYear+" hoc lop " + grade)

    //kotlin strings
    val adress = "Ngan Thuan"
    val city = "Ngan Thuan" // Declaring a new variable with the same literal value as 'adress'
    println(adress[3])
    println("the length of the adress is " +  adress.length)
    println(adress.uppercase())
    println(city==adress)
    println(city.compareTo(adress))
    var txt1 = "It's alright"
    println(txt1)
    println("the length of the adress is ${adress.length}"   )
}