package org.example.exerciciosDasAulas.factoryAdapterFacade.factory;

/*
 * ATIVIDADE FACTORY
 *
 * Questão 1. Qual problema o Factory resolve?
 *    Resposta: Ele junta num lugar só a decisão de qual objeto criar. Se os ifs que escolhem
 *    o objeto ficassem espalhados pelo main e por outras partes do programa, quando surgisse
 *    um tipo novo (ex.: Passaro) eu teria que procurar e mudar todos esses lugares, e seria
 *    fácil esquecer algum. Com a fábrica, eu mudo só a fábrica e o resto do código continua igual.
 *
 * Questão 2. O método da fábrica normalmente devolve o objeto criado com qual tipo?
 *    Resposta: b) O tipo da interface (ex.: Animal)
 */
public class AtividadeFactory {
    public static void main(String[] args) {
        // Questão 3: o main não tem new Cachorro() nem new Gato(), quem cria é a fábrica
        Animal cachorro = AnimalFactory.getAnimal("cachorro");
        Animal gato = AnimalFactory.getAnimal("gato");

        cachorro.emitirSom();
        gato.emitirSom();
    }
}
