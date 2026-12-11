package org.example.exerciciosDasAulas.teoricaSpring;

/*
 * ATIVIDADE TEÓRICA DE SPRING
 *
 * 1 - O que é uma API?
 *     É um conjunto de regras que permite que um sistema converse com outro. Um sistema faz um
 *     pedido de um jeito combinado e a API devolve uma resposta, sem que um precise saber como
 *     o outro funciona por dentro.
 *
 * 2 - O que é JSON?
 *     É um formato de texto para trocar dados, organizado em pares de chave e valor.
 *     Ex.: { "nome": "Thor", "idade": 3 }. É o formato mais usado nas APIs.
 *
 * 3 - O que é HTTP?
 *     É o protocolo de comunicação da web, ou seja, as regras de como o cliente (navegador,
 *     Postman, front-end) envia uma requisição e o servidor devolve uma resposta.
 *
 * 4 - O que é Controller?
 *     É a classe que recebe as requisições que chegam na API, decide o que fazer com cada uma
 *     e devolve a resposta.
 *
 * 5 - O que é um verbo HTTP?
 *     É o que indica a ação que a requisição quer fazer: buscar, criar, alterar ou apagar.
 *
 * 6 - O que é um Recurso?
 *     É a "coisa" que a API disponibiliza e manipula, por exemplo funcionarios, produtos, pedidos.
 *
 * 7 - O que é um PATH (id)?
 *     É uma parte variável dentro do caminho da URL que identifica um recurso específico.
 *     Ex.: /funcionarios/5 -> o 5 é o id do funcionário.
 *
 * 8 - O que é um Query Parameter?
 *     São parâmetros que vão depois do "?" na URL, normalmente para filtrar ou ordenar.
 *     Ex.: /funcionarios?cargo=dev&pagina=2
 *
 * 9 - O que é REST?
 *     É um estilo de arquitetura para criar APIs: usa os verbos HTTP para as ações, URLs para
 *     identificar os recursos, cada requisição é independente (sem guardar estado) e
 *     normalmente troca dados em JSON.
 *
 * 10 - O que é um endpoint?
 *     É um "endereço" da API: a combinação de um verbo HTTP com um caminho.
 *     Ex.: GET /funcionarios
 *
 * 11 - Quais são as partes de uma URL? (ex: http://localhost:8080/funcionarios)
 *     http         -> protocolo
 *     localhost    -> domínio / host (onde está o servidor)
 *     8080         -> porta
 *     /funcionarios -> caminho (path), que aponta o recurso
 *     (e, se tiver, ?chave=valor -> query parameters)
 *
 * 12 - O que é um status code? O que significam o 200 e o 404?
 *     É um número que o servidor devolve dizendo como foi o resultado da requisição.
 *     200 = OK, deu tudo certo. 404 = Not Found, o recurso não foi encontrado.
 *
 * 13 - O que é o corpo (body) de uma requisição?
 *     É a parte da requisição que carrega os dados enviados, normalmente em JSON.
 *     É usado principalmente no POST e no PUT, por exemplo para mandar os dados de um
 *     funcionário novo.
 *
 * 14 - O que é MVC? O que faz cada letra?
 *     É um padrão que separa a aplicação em três partes:
 *     M - Model: os dados e as regras de negócio.
 *     V - View: o que é mostrado para o usuário (numa API REST, a resposta em JSON).
 *     C - Controller: recebe as requisições e faz a ponte entre a View e o Model.
 *
 * 15 - O que é o Spring Boot?
 *     É um framework Java que facilita criar aplicações e APIs com o Spring. Ele já vem com
 *     muita configuração pronta e com um servidor embutido (Tomcat), então dá pra rodar o
 *     projeto rapidinho.
 *
 * 16 - O que é uma anotação no Spring? Dê um exemplo.
 *     É uma marcação com @ em cima de uma classe, método ou atributo que diz ao Spring o que
 *     aquilo é ou como deve se comportar. Ex.: @RestController, @GetMapping.
 *
 * 17 - O que faz o @RestController?
 *     Diz ao Spring que a classe é um controller de API REST, ou seja, que os métodos dela
 *     recebem requisições e devolvem os dados direto na resposta (em JSON).
 *
 * 18 - O que faz o @GetMapping?
 *     Liga um método a uma requisição GET em um caminho. Ex.: @GetMapping("/funcionarios")
 *     faz o método rodar quando alguém faz GET /funcionarios.
 *
 * 19 - Quais são os verbos HTTP?
 *     GET (buscar), POST (criar), PUT (alterar tudo), PATCH (alterar uma parte) e
 *     DELETE (apagar). Existem outros menos usados, como HEAD e OPTIONS.
 *
 * 20 - O que faz o @PathVariable?
 *     Pega o valor que veio no caminho da URL e coloca num parâmetro do método.
 *     Ex.: em /funcionarios/{id}, o @PathVariable Long id recebe o 5 de /funcionarios/5.
 *
 * 21 - O que faz o @RequestParam?
 *     Pega o valor de um query parameter da URL e coloca num parâmetro do método.
 *     Ex.: em /funcionarios?cargo=dev, o @RequestParam String cargo recebe "dev".
 *
 * 22 - O que significam os status 201 e 204?
 *     201 = Created, o recurso foi criado com sucesso (normalmente depois de um POST).
 *     204 = No Content, deu certo mas não tem nada para devolver no corpo (comum no DELETE).
 *
 * 23 - O que é um Repository?
 *     É a camada responsável por acessar o banco de dados: salvar, buscar, alterar e apagar
 *     os dados. No Spring, geralmente é uma interface que estende JpaRepository e já vem com
 *     esses métodos prontos.
 */
public class AtividadeTeoricaSpring {
}
