//If/Else statements
// condition true then if block will executes othere wise else block of code
fun ifelse(){
    println("Enter your age:")
    val age = readLine()!!.toInt()  // take input as string → convert to Int
    if(age>=18){
        println("you are eligible for the vote")
    }
    else{
        println("you are not eligible for the vote becauser you are minor");
    }
}
fun main(){
    ifelse();
}

