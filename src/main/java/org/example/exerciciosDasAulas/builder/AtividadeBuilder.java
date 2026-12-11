package org.example.exerciciosDasAulas.builder;

/*
 * ATIVIDADE BUILDER
 * Refatoração da atividade de construtores usando o Builder (com Lombok).
 *
 * Agora cada valor aparece junto com o nome dele (.perfume(true), .laco(true)...),
 * então dá pra entender a linha sem abrir a classe. E o que eu não quero eu
 * simplesmente não escrevo: boolean já começa false, double começa 0 e a
 * observação começa vazia por causa do @Builder.Default.
 */
public class AtividadeBuilder {
    public static void main(String[] args) {
        Agendamento thor = Agendamento.builder()
                .nomePet("Thor")
                .servico("banho")
                .horario("14h")
                .perfume(true)
                .laco(true)
                .observacao("alérgico a shampoo")
                .desconto(10)
                .build();

        Agendamento luna = Agendamento.builder()
                .nomePet("Luna")
                .servico("tosa")
                .horario("10h")
                .build();

        Agendamento mel = Agendamento.builder()
                .nomePet("Mel")
                .servico("banho")
                .horario("16h")
                .hidratacao(true)
                .build();

        thor.mostrar();
        luna.mostrar();
        mel.mostrar();
    }
}
