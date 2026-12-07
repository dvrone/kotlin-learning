// single-line comments start with //
/*
 multi-line comments look like this.
*/

fun main(args: Array<String>) {
    val fooVal = 10
    var fooVar = 10
    // fooVar = 20 // fooVar can be reassigned
    
    val foo: Int = 7
    
    val fooString: String = "my string is here"
    val barString: String = "printing on a new line?\nno problem"
    val bazString: String = "do you want to add a tab?\tno problem"
    println(fooString)
    println(barString)
    println(bazString)
    
    val fooRawString: String = """
        fun greeting(name: String): String {
            return name
        }
    """
    println(fooRawString)
    
    val fooStringTemplate: String = "$fooString has ${fooString.length} characters"
    println(fooStringTemplate)
    
    val fooNullable: String? = "abc"

	print("What is your name?: ")
	val name: String = readln()
	print("Okay, $name how old are you?: ")
	var age: Int = readln().toInt()
	println("Hello $name, you are $age y.o.")

}
