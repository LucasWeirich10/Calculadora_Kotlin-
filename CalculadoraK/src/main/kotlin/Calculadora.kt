fun main() {
   var continuar = "sim" //variavel que controla a repetição essa variavel guarda o sim

   while (continuar == "sim") {   //aqui é o loop quando o continuar receber o sim no final ele repete o codigo

       println("Vamos Calcular")

       println("Digite um numero :")
       var numeroUm: Int = readln().toInt() // variavel com nome de numeroUm recebe um numero Int o readln vai ler
                                                // oque o usuario escreveu como primeiro numero e vai guardar na variavel
       println("Digite outro numemo")
       var numeroDois: Int = readln().toInt()

       print("Digite uma operação:")
       var operador: String = readln()

       when (operador) {      //o when chama a variavel operador que recebe texto e vai ver se oque o usuario escreveu
           "+" -> print(numeroUm + numeroDois)    //se o usuario escreveu + ele vai imprimir o priemiro e assim por diante
           "-" -> print(numeroUm - numeroDois)
           "*" -> print(numeroUm * numeroDois)
           "/" -> print(numeroUm / numeroDois)
           else -> println("opração não encontrada")   // e se o when nao encontrar ele cai no else
       }

       println("\n\nDeseja fazer uma nova opração? (sim/nao")
       continuar = readln().lowercase() // aqui é oque falei la em cima quando a variavel contin uar receber o sim ela repete 
   }

    println("Operação finalizada!")
}