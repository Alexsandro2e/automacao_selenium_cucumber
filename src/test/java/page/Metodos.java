package page;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Metodos {
    WebElement element;
    WebDriver driver;
    String esperado;

    public Metodos() {
      WebElement usuario =  driver.findElement(By.xpath("//*[@class='title']"));


//    public void validar(String Esperado) {
//        String Atual = driver.findElement(By.xpath(esperado)).getText();
//      assertEquals(Esperado, Atual);
//    }
//}

        }
    }
