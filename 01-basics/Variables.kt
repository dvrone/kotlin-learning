fun main(args: Array<String>) {
	val playerName: String = "Diyorbek" // You cannot change your name, because it was created with `val`.
	var health: Int = 100 // 
	var xp: Int = 0

	println("🎮 Player: $playerName")
	println("❤️ HP: $health")
	println("⭐ XP: $xp")

	xp += 50
	health -= 20

	println("\n--- AFTER BATTLE ---")
	println("❤️ HP: $health")
	println("⭐ XP: $xp")
}
