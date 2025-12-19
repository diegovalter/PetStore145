// 1 - Pacote (Grupo de Classes Reunidas)
package petstore;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

import java.io.IOException;
// 2 - Imports / Framework e Bibliotecas
import java.nio.file.Files; // Cuida de operações com pastas e arquivos
import java.nio.file.Paths; // Cuida de direcionar pastas e arquivos

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import com.google.gson.Gson;
 
// 3 - Classe
@TestMethodOrder(MethodOrderer.OrderAnnotation.class) // Ativa a ordenação
public class TestPet {
    // 3.1 - Atributos
        static String uri = "https://petstore.swagger.io/v2/pet";
        static String ct =  "application/json";    // content-type
        static int petId = 384076;           // id do animal
        static String petName = "Aiko";
        static String categoryName = "dog";
        static String tag0Name = "vacinado";
       
 
    // 3.2 - Funções de Apoio
    public String lerJson(String caminhoJson) throws IOException {
        return new String(Files.readAllBytes(Paths.get(caminhoJson)));
    } // Final lerJson
 
   
    // 3.3 - Métodos e Funções em sim
 
    // Incluir - Create - Post
    // visibilidade Tipo
    // public       String = Texto
    // private      int    = número inteiro
    @Test @Order(1)
    public void postPet() throws IOException {
        String jsonbody = lerJson("data/pet.json");
        // Grande linha de comando para realizar
        // um metodo de uma API
        given()                                                 // Dado
            .contentType(ct)       // Tipo de conteúdo / formato transmissão
            .log().all()                                       // Exibir o envio (requisição)
            .body(jsonbody)                                   // Conteúdo mensagem
        .when()                                              // Quando
            .post(uri)                                      // Método Post (endpoint)
        .then()                                            // Então
            .log().all()                                  // Exibir resposta
            .statusCode(200)          // Validar status code (comunicação)
            .body("name", is("Aiko"));       // Validar conteúdo da resposta
           
    } // Final postPet
    @Test @Order(2)
    public void GetPet(){
        given()                         // Dado que
            .contentType(ct)            // Formato transmissão
            .log().all()
            .header("", "api_key" + TestUser.login())
        .when()                         // Quando
            .get(uri + "/" + petId)     // Consulta URL/pet/petid
        .then()
            .log().all()
            .statusCode(200)
            .body("name", is(petName))
            .body("id", is(petId))
            .body("category.name", is(categoryName))
            .body("tags[0].name", is(tag0Name));
            
    } // Final do Get
    @Test @Order(3)
    public void PutPet() throws IOException{
        String jsonBody = lerJson("data/petput.json");

        given()
            .contentType(ct)
            .log().all()
            .body(jsonBody)
        .when()
            .put(uri)
        .then() 
            .log().all()
            .statusCode(200)
            .body("name", is(petName))
            .body("id", is(petId))
            .body("category.name", is(categoryName))
            .body("tags[0].name", is(tag0Name));   

    }   // final do Put

    @Test @Order(4)
    public void DeletePet(){
        given()
            .contentType(ct)
            .log().all()
        .when()
            .delete(uri + "/" + petId)
        .then()
            .log().all()
            .statusCode(200)
            .body("code", is(200))
            .body("type", is("unknown"))
            .body("message", is(String.valueOf(petId)))
            ;
    } // Final do Delete

    // DDT - Data Driven Testing
    // Teste com Json (Body) parametrizado

    @ParameterizedTest @Order(5)
    @CsvFileSource(resources = "/pets.csv", numLinesToSkip = 1, delimiter = ',')
    public void PostPetDDT(
        int petId,
        String petName,
        int catId,
        String catName,
        String status1,
        String status2 // para um futuro PUT
    ) // fim dos campos contidos no csv
    {   // Início do código do PostPetDDt

        // Criar a classe pet para receber os dados (funciona como um template)
        Pet pet = new Pet(); // instancia o objeto pet a partir da classe Pet
        Pet.Category category = pet.new Category(); // instancia a subclasse
        Pet.Tag[] tags = new Pet.Tag[2]; // instancia a sublasse tags com dois espaços
        pet.id = petId;
        pet.category = category;
        pet.category.id = catId;
        pet.category.name = catName;
        pet.name = petName;
        pet.tags = tags;
        tags[0] = pet.new Tag();
        tags[1] = pet.new Tag();
        pet.tags[0].id = 1;
        pet.tags[0].name = "vacinado";
        pet.tags[1].id = 2;
        pet.tags[1].name = "vermifugado";
        pet.status = status1;

        // criar um json a partir do objeto pet preenchido com os dados do csv
        Gson gson = new Gson();
        String jsonbody = gson.toJson(pet);

        given()                                                 // Dado
            .contentType(ct)       // Tipo de conteúdo / formato transmissão
            .log().all()                                       // Exibir o envio (requisição)
            .body(jsonbody)                                   // Conteúdo mensagem
        .when()                                              // Quando
            .post(uri)                                      // Método Post (endpoint)
        .then()                                            // Então
            .log().all()                                  // Exibir resposta
            .statusCode(200)          // Validar status code (comunicação)
            .body("id", is(petId))
            .body("name", is(petName))       // Validar conteúdo da resposta
            .body("category.id", is(catId))
            .body("category.name", is(catName))
            .body("status", is(status1))
            ;

    }   // Final do PostPetDDT

 
       
} // Final Classe Pet