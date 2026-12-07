fun main() {
	var playerHP = 100
	var monsterHP = 80

	var playerDamage = 25
	var monsterDamage = 15

	// println("Player\nHP: $playerHP, Damage: $playerDamage\n")
	// println("Monster\nHP: $monsterHP, Damage: $monsterDamage")

	// monsterHP -= playerDamage
	// println("Player attacks monster (monster - $playerDamage)")

	// playerHP -= monsterDamage
	// println("Monster attacks player (player - $monsterDamage)")

	// println("Player\nHP: $playerHP, Damage: $playerDamage\n")
	// println("Monster\nHP: $monsterHP, Damage: $monsterDamage")

	// val isMonsterAlive = monsterHP > 0
	// if (isMonsterAlive) println("Monster is alive")
	
	val a = 10
	val b = 3
	
	println("a + b = ${a + b}")
	println("a - b = ${a - b}")
	println("a * b = ${a * b}")
	println("a / b = ${a / b}")
	println("a % b = ${a % b}")
	
	var gold = 100
	
	// println(gold += 50) // error
	// println(gold -= 20) // error
	// println(gold *= 2) // error
	// println(gold /= 2) // error
	// println(gold %= 100) // error
	
	gold += 50
	println(gold)
	
	gold -= 20
	println(gold)
	
	gold *= 2
	println(gold)
	
	gold /= 2
	println(gold)
	
	gold %= 100
	println(gold)
	
	println(playerHP > monsterHP)
	println(playerHP == monsterHP)
	println(playerHP != monsterHP)
	
	val hasWeapon = true
	val hasEnergy = false
	
	println(hasWeapon && hasEnergy)
	println(hasWeapon || hasEnergy)
	println(!hasWeapon)
	println(!!hasEnergy)
	
	var level = 1
	level++
	level++
	level--
	println(level++) // is error, NO IT WORKS
}
