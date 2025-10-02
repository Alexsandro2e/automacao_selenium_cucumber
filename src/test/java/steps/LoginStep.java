package steps;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;

import org.junit.jupiter.api.DisplayName;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import page.Metodos;

import static org.junit.Assert.assertEquals;


public class LoginStep {
    WebDriver driver;
    WebElement elemento;
    Metodos metodo;

    @DisplayName("01- Cadastro com sucesso")
    @Dado("que esteja no Para Bank")
    public void queEstejaNoParaBank() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

    }
    @E("sigo para o cadastro")
    public void sigoParaOCadastro() {
        driver.findElement(By.xpath("//a[text()='Register']")).click();

    }

    @Quando("fornesso dados validos")
    public void fornessoDadosValidos() {
        driver.findElement(By.id("customer.firstName")).sendKeys("Marcos");
        driver.findElement(By.id("customer.lastName")).sendKeys("Vinicius");
        driver.findElement(By.id("customer.address.street")).sendKeys("Rua Marieta Silva de Azevedo");
        driver.findElement(By.id("customer.address.city")).sendKeys("Ribeirão das Neves");
        driver.findElement(By.id("customer.address.state")).sendKeys("MG");
        driver.findElement(By.id("customer.address.zipCode")).sendKeys("33902-530");
        driver.findElement(By.id("customer.phoneNumber")).sendKeys("(31) 98475-4323");
        driver.findElement(By.id("customer.ssn")).sendKeys("425.813.418-07");
        driver.findElement(By.name("customer.username")).sendKeys("Marcos_158");
        driver.findElement(By.name("customer.password")).sendKeys("Marcos@123");
        driver.findElement(By.id("repeatedPassword")).sendKeys("Marcos@123");
        driver.findElement(By.xpath("//input[@value='Register']")).click();

   }

    @Entao("cadastro e efetuado com sucesso")
    public void cadastroEEfetuadoComSucesso() {
        WebElement titulo = driver.findElement(By.xpath("//*[@class='title']"));
         String textoReal = titulo.getText();
         String textoEsperado = "Welcome Marcos_158";
        assertEquals(textoEsperado, textoReal );
        driver.quit();

    }
    @DisplayName("02- Login com sucesso")
    @Dado("passo usuario cadastrado valido")
    public void passo_usuario_cadastrado_valido() {
        driver.findElement(By.name("username")).sendKeys("Marcos_158");
        driver.findElement(By.name("password")).sendKeys("Marcos@123");

    }
    @Quando("clico em LOG IM")
    public void clico_em_log_im() {
        driver.findElement(By.xpath("//input[@value='Log In']")).click();
    }
    @Entao("login e efetuado com sucesso")
    public void login_e_efetuado_com_sucesso() {
        driver.findElement(By.xpath("//a[text()='Log Out']")).click();
        driver.quit();

    }

    @DisplayName("03- Usuario ja cadastrado")
    @Dado("cliclo em Register")
    public void cliclo_em_register() {
        driver.findElement(By.xpath("//a[text()='Register']")).click();
    }
    @Dado("fornesso dados cadastrado")
    public void fornesso_dados_cadastrado() {
        driver.findElement(By.id("customer.firstName")).sendKeys("Marcos");
        driver.findElement(By.id("customer.lastName")).sendKeys("Vinicius");
        driver.findElement(By.id("customer.address.street")).sendKeys("Rua Marieta Silva de Azevedo");
        driver.findElement(By.id("customer.address.city")).sendKeys("Ribeirão das Neves");
        driver.findElement(By.id("customer.address.state")).sendKeys("MG");
        driver.findElement(By.id("customer.address.zipCode")).sendKeys("33902-530");
        driver.findElement(By.id("customer.phoneNumber")).sendKeys("(31) 98475-4323");
        driver.findElement(By.id("customer.ssn")).sendKeys("425.813.418-07");
        driver.findElement(By.name("customer.username")).sendKeys("Marcos_158");
        driver.findElement(By.name("customer.password")).sendKeys("Marcos@123");
        driver.findElement(By.id("repeatedPassword")).sendKeys("Marcos@123");

    }
    @Quando("clico em REGISTER")
    public void clico_em_register() {
        driver.findElement(By.xpath("//input[@value='Register']")).click();

    }
    @Entao("mensagem de erro e apresentada")
    public void mensagem_de_erro_e_apresentada() {
        WebElement erro = driver.findElement(By.id("customer.username.errors"));
        String atual = erro.getText();
        String esperado = "This username already exists.";
        assertEquals(esperado,atual);
        driver.quit();

    }




}
