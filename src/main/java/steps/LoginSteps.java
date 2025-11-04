package steps;

import hooks.Hooks;
import io.cucumber.java.pt.*;
import org.openqa.selenium.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LoginSteps {
    WebDriver driver = Hooks.getDriver();

    @Dado("que estou na página do Google")
    public void acessar_google(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.google.com");
    }

    @Quando("eu pesquiso por {string}")
    public void pesquisar (String termo){
        driver.findElement(By.name("q")).sendKeys(termo + Keys.ENTER);
    }

    @Entao("o resultado contém {string}")
    public void valida_resultado(String palavra){
        boolean conteudo = driver.getPageSource().contains(palavra);
        driver.quit();
        assert conteudo;
    }

    @Dado("que eu acesse a pagina do Youtube")
    public void que_eu_acesse_a_pagina_do_youtube() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.youtube.com");
    }

    @Quando("informo no campo de busca o artista {string}")
    public void informo_no_campo_de_busca_o_artista(String artista) {
        driver.findElement(By.name("search_query")).sendKeys(artista + Keys.ENTER);
    }

    @Entao("o resultado contem videos relacionado a busca efetuada")
    public void o_resultado_contem_videos_relacionado_a_busca_efetuada() {

    }
}
