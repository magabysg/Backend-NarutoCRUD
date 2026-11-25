<h1 align="center">🍥 API Naruto 🍥</h1> 
<p align="center"> <img src="shuriken.gif" width="120" alt="Shuriken girando"></p> 
<p align="center"> API REST feita com <b>Java</b> e <b>Spring Boot</b> para cadastrar os personagens do mundo ninja. </p> 
<hr> 
<h2>📜 Sobre o projeto</h2> 
<p> Este projeto permite criar, listar, alterar e deletar personagens de Naruto. Cada personagem guarda informações como nome, elemento, vila e se é Jinchuriki, Kage ou Nukenin. </p> 
<h2>🛠️ Tecnologias</h2> 
<ul> 
  <li>Java</li> 
  <li>Spring Boot</li> 
  <li>Spring Data JPA</li>
  <li>Banco de dados relacional</li> 
</ul> 
<h2>🥷 Campos do Personagem</h2> 
<table> 
  <tr> 
    <th>Campo</th> 
    <th>Descrição</th> 
  </tr> 
  <tr> 
    <td>id</td> 
    <td>Número gerado automaticamente</td> 
  </tr> 
  <tr> 
    <td>nome</td> 
    <td>Nome do personagem (obrigatório)</td> 
  </tr> 
  <tr> 
    <td>sexo</td> 
    <td>Sexo do personagem</td> 
  </tr> <tr> <td>elemento</td> 
    <td>Elemento de chakra (fogo, água, vento...)</td> 
  </tr> <tr> <td>jinchuriki</td> 
    <td>Bijuu que carrega, se tiver</td> 
  </tr> 
  <tr> 
    <td>vila</td> 
    <td>Vila ninja de origem</td> 
  </tr> <tr> <td>kage</td> 
    <td>Título de Kage, se tiver</td> 
  </tr> <tr> <td>nukenin</td> 
    <td>Se é um ninja renegado</td> 
  </tr>
</table>
<h2>🔗 Endpoints</h2> 
<table> 
  <tr> 
    <th>Método</th> 
    <th>Rota</th> 
    <th>O que faz</th> 
  </tr> 
  <tr>
    <td>GET</td>
    <td>/api/personagem</td>
    <td>Lista todos os personagens</td> 
  </tr> <tr> <td>POST</td> <td>/api/personagem</td> 
    <td>Cria um personagem</td> 
  </tr> 
  <tr> 
    <td>PUT</td>
    <td>/api/personagem/{id}</td>
    <td>Altera um personagem</td>
  </tr> <tr> <td>DELETE</td> 
    <td>/api/personagem/{id}</td> 
    <td>Deleta um personagem</td>
  </tr> </table> 
  <h2>📦 Exemplo de JSON</h2> 
  <pre> { "nome": "Naruto Uzumaki", "sexo": "Masculino", "elemento": "Vento", "jinchuriki": "Kurama", "vila": "Konoha", "kage": "Hokage", "nukenin": "Não" } </pre> 
  <h2>▶️ Como rodar</h2> 
  <ol> 
    <li>Clone o repositório.</li> 
    <li>Configure o banco de dados no arquivo <code>application.properties</code>.</li> 
    <li>Execute a aplicação.</li> 
    <li>Acesse <code>http://localhost:8080/api/personagem</code>.</li>
  </ol> 
  <hr> 
  <p align="center"> <img src="shuriken.gif" width="60" alt="Shuriken girando">
    <br>
    <i>"Esse é o meu jeito ninja!"</i>
  </p>
