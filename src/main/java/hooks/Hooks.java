package hooks;

import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class Hooks {

    private static WebDriver driver;

    @Before
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        System.out.println(">>>Abrir Navegador");
    }

    @After
    public void tearDown(Scenario scenario){
        try {
            if(scenario.isFailed()){
                final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Screenshot do erro");

                //Salvar screenshot em diretorio definido
                File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

                File screenshotDir = new File("target/screenshots");
                if(!screenshotDir.exists())
                    screenshotDir.mkdir();

                File destino = new File(screenshotDir, scenario.getName().replaceAll("", "_") + ".png");
                Files.copy(screenshotFile.toPath(), destino.toPath());

                System.out.println(">>> Screenshot salvo em: " + destino.getAbsolutePath());
            }
        }catch (IOException e){
            System.out.println("Erro ao salvar screenshot:" + e.getMessage());

        }catch (Exception e){
            System.out.println("Erro inesperado ao capturar screenshot: " + e.getMessage())  ;

        } finally {
            if (driver != null){
                System.out.println(">>>Fechar Navegador");
                driver.quit();
            }
        }
    }

    // adicionar tempo de execução tela a tela via nevegador
    @AfterStep
    public void afterEachSteo() throws InterruptedException{
        Thread.sleep(1500);

    }
    public static WebDriver getDriver(){
        return driver;
    }
}
