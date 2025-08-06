package com.example.robomarciano.`class`

class RoboMarciano {

    fun responda(mensagem: String): String {
        val msg = mensagem.trim()

        // 5. Mensagem vazia
        if (msg.isEmpty()) return "Não me incomode"

        val isPergunta = msg.endsWith("?")
        val hasUppercaseWord = msg.split(" ").any { it.isNotEmpty() && it == it.uppercase() && it.any { ch -> ch.isLetter() } }
        val containsEu = msg.contains(" eu ", ignoreCase = true) || msg.lowercase().startsWith("eu ") || msg.lowercase().endsWith(" eu") || msg.lowercase() == "eu"

        // 3. Grito + pergunta
        if (isPergunta && hasUppercaseWord) return "Relaxa, eu sei o que estou fazendo!"

        // 2. Grito (qualquer palavra toda maiúscula)
        if (hasUppercaseWord) return "Opa! Calma aí!"

        // 1. Pergunta
        if (isPergunta) return "Certamente"

        // 4. Contém "eu"
        if (containsEu) return "A responsabilidade é sua"

        // 6. Qualquer outra coisa
        return "Tudo bem, como quiser"
    }
}
