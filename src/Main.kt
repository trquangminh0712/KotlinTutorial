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
    val ísPhuTanskinny = false
    val isPhuTanfat = true
    println(isPhuTanfat)
    println(ísPhuTanskinny)
    var phutanweight = 100
    var quangminhweight = 70
    println(phutanweight > quangminhweight)
    println(phutanweight < quangminhweight)
    if(phutanweight>quangminhweight){
        println("Phú Tân béo hơn Quang Minh")
    }
    else if(phutanweight ==quangminhweight){
    println("Phú Tân béo bằng với Quang Minh")
    }
    else{
        println("Phú Tân gầy hơn Quang Minh")
    }
    var weight= 100
    val greeting=if(weight>80) "chao beo" else "chao gay"
    println(greeting)
    val chieucao = 160
    val dangnguoi = when(chieucao){
     150 -> "sieu lun"
     160 -> "lun"
     170 -> "trungbinh"
     180 -> "cao"
     else -> "khong biet"
    }
 println(dangnguoi)
    var i= 0
    while(i<10){
        println(i)
        i++
    }

}