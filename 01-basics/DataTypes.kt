fun main(args: Array<String>) {
	val name = "Diyorbek"

	var age: Int = 20
	var height: Double = 1.89
	var isAlive: Boolean = true
	var level: Int = 20
	var rank: Char = 'D'
	var gold: Long = 2_323_423L

	println("\n--- CHARACTER PROFILE ---")
	println("👤 Name: $name")
	println("📏 Height: $height (m)")
	println("🫀 Is Alive: $isAlive")
	println("📊 Level: $level")
	println("🥈 Rank: $rank")
	println("🪙 Gold: $gold")

	val small: Byte = 127 // size: 8 bit, min: -128, max: 127
	val medium: Short = 32_000 // size: 16 bit, min: -32_768, max: 32_767
	val normal: Int = 2_000_000_000 // size: 32 bit, min: -2_147_483_648, max: 2_147_483_647
	val large: Long = 9_000_000_000L // size: 64 bit min: $-2^{63}$, max: $2^{63}-1$
	val pi: Float = 3.14159F // size: 32 bit, Range of values (approximate): $\pm 1.4 \times 10^{-45} \text{ to } \pm 3.4 \times 10^{38}$
	val precisePi: Double = 3.141592653589793 // size: 64 bit, Range of values (approximate): $\text{From } \pm 4.9 \times 10^{-324} \text{ to } \pm 1.8 \times 10^{308}$
	
	// Boolean: size 1 byte, true, false
	// Char: size: 16 bit, '\u0000' - '\uFFFF'
	// String: Variable Text, length depends on memory
	
	val newRank: Char = 'S'
	val letter: Char = 'A'

	val canEnter: Boolean = true
	val hasTicket: Boolean = false
}
