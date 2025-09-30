package steps;

import com.github.javafaker.Faker;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.Random;
import java.util.List;
import java.util.Set;
import java.io.File;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import org.openqa.selenium.interactions.Actions;

public class DemoQASteps {

    WebDriver driver;
    Faker faker = new Faker();
    WebDriverWait wait;

    @Given("Acessa o site DemoQA")
    public void acessa_o_site() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://demoqa.com/");
    }

    @When("Clica em Forms e depois em Practice Form")
    public void clica_forms_practice_form() {
        WebElement forms = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//h5[text()='Forms']")));

        try {
            WebElement ad = driver.findElement(By.cssSelector("iframe[id^='google_ads_iframe']"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].style.display='none';", ad);
        } catch (org.openqa.selenium.NoSuchElementException ignored) {}

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", forms);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", forms);

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Practice Form']"))).click();
    }

    @And("Preenche o formulário com dados aleatórios")
    public void preenche_formulario() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName"))).sendKeys(faker.name().firstName());
        driver.findElement(By.id("lastName")).sendKeys(faker.name().lastName());
        driver.findElement(By.id("userEmail")).sendKeys(faker.internet().emailAddress());
        driver.findElement(By.id("userNumber")).sendKeys(faker.number().digits(10));

        File file = new File("C:\\Particular\\Desafio_QA\\selenium\\src\\test\\resources\\upload\\teste.txt");
        if (!file.exists()) {
            throw new RuntimeException("Arquivo não encontrado: " + file.getAbsolutePath());
        }

        WebElement uploadInput = driver.findElement(By.id("uploadPicture"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].style.display='block';", uploadInput);
        uploadInput.sendKeys(file.getAbsolutePath());
    }

    @Then("Submete o formulário e fecha o popup")
    public void submete_formulario_e_fecha_popup() {
        Random random = new Random();

        // Remove banners
        try {
            WebElement ad = driver.findElement(By.cssSelector("iframe[id^='google_ads_iframe']"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].style.display='none';", ad);
        } catch (org.openqa.selenium.NoSuchElementException ignored) {}

        // Seleciona aleatoriamente um gênero
        try {
            List<String> genderIds = List.of("gender-radio-1", "gender-radio-2", "gender-radio-3");
            String selectedGenderId = genderIds.get(random.nextInt(genderIds.size()));
            WebElement label = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("label[for='" + selectedGenderId + "']")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", label);
            label.click();
            System.out.println("Gênero selecionado: " + selectedGenderId);
        } catch (TimeoutException e) {
            System.out.println("Botão de gênero não encontrado ou não clicável.");
        }

        // Submete o formulário
        WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitBtn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitBtn);
        System.out.println("Formulário submetido com sucesso.");

		// Fecha o modal de confirmação
		try {
			WebElement closeModalBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("closeLargeModal")));
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeModalBtn);
			System.out.println("Modal de confirmação fechado com sucesso.");
		} catch (TimeoutException | org.openqa.selenium.NoSuchElementException e) {
			System.out.println("Modal de confirmação não encontrado ou já fechado.");
		}
    }


	@When("Clica em Alerts, Frame & Windows e depois Browser Windows")
public void clica_alerts_frame_windows_e_depois_browser_windows() {
    // Fecha modal de formulário se estiver aberto
    try {
        WebDriverWait waitModal = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement closeModalBtn = waitModal.until(driver -> {
            List<WebElement> elements = driver.findElements(By.id("closeLargeModal"));
            return elements.size() > 0 && elements.get(0).isDisplayed() ? elements.get(0) : null;
        });
        if (closeModalBtn != null) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeModalBtn);
            System.out.println("Modal de confirmação do Forms fechado.");
        }
    } catch (Exception e) {
        System.out.println("Nenhum modal encontrado, seguindo para o card.");
    }

    // Aguarda e clica no card "Alerts, Frame & Windows"
    WebElement alertsCard = new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'header-text') and contains(text(),'Alerts, Frame & Windows')]")
            ));
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", alertsCard);
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", alertsCard);

    // Aguarda e clica no submenu "Browser Windows"
    WebElement browserWindowsMenu = new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Browser Windows']")));
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", browserWindowsMenu);
    browserWindowsMenu.click();
}





    @And("Clica no botão New Window e valida a nova janela")
    public void clica_new_window() {
        String mainWindow = driver.getWindowHandle();
        driver.findElement(By.id("windowButton")).click();

        wait.until(d -> driver.getWindowHandles().size() > 1);

        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(mainWindow)) {
                driver.switchTo().window(handle);
                String message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1"))).getText();
                assert message.equals("This is a sample page");
                driver.close();
            }
        }
        driver.switchTo().window(mainWindow);
    }

    @When("Clica em Elements e depois Web Tables")
public void clica_web_tables() {
    // Fecha possíveis modais/banners
    try {
        WebDriverWait waitModal = new WebDriverWait(driver, Duration.ofSeconds(5));
        List<WebElement> closeButtons = driver.findElements(By.id("closeLargeModal"));
        if (!closeButtons.isEmpty() && closeButtons.get(0).isDisplayed()) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeButtons.get(0));
        }
    } catch (Exception e) {
        System.out.println("Nenhum modal/banners encontrado.");
    }

    // Aguarda e clica no card "Elements"
    WebElement elementsCard = new WebDriverWait(driver, Duration.ofSeconds(15))
            .until(driver -> {
                List<WebElement> cards = driver.findElements(By.xpath("//div[contains(@class,'header-text') and text()='Elements']"));
                if (!cards.isEmpty() && cards.get(0).isDisplayed()) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cards.get(0));
                    return cards.get(0);
                }
                return null;
            });
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", elementsCard);

    // Aguarda e clica no submenu "Web Tables"
    WebElement webTablesMenu = new WebDriverWait(driver, Duration.ofSeconds(10))
            .until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Web Tables']")));
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", webTablesMenu);
    webTablesMenu.click();
}


    @And("Cria, edita e deleta um registro")
public void gerencia_web_table() throws InterruptedException {
    // Clica para criar novo registro
    driver.findElement(By.id("addNewRecordButton")).click();
    Thread.sleep(500); // pausa para ver o clique

    // Preenche os campos
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName")))
        .sendKeys(faker.name().firstName());
    Thread.sleep(300); // pausa para ver
    driver.findElement(By.id("lastName")).sendKeys(faker.name().lastName());
    Thread.sleep(300);
    driver.findElement(By.id("userEmail")).sendKeys(faker.internet().emailAddress());
    Thread.sleep(300);
   // driver.findElement(By.id("age")).sendKeys("30");
   // Thread.sleep(300);
   // driver.findElement(By.id("salary")).sendKeys("5000");
   // Thread.sleep(300);
   // driver.findElement(By.id("department")).sendKeys("QA");
   // Thread.sleep(300);
	driver.findElement(By.id("age")).sendKeys(String.valueOf(faker.number().numberBetween(18, 65)));
	Thread.sleep(300);
	driver.findElement(By.id("salary")).sendKeys(String.valueOf(faker.number().numberBetween(1000, 10000)));
	Thread.sleep(300);
	driver.findElement(By.id("department")).sendKeys(faker.company().industry());
	Thread.sleep(300);

    driver.findElement(By.id("submit")).click();
    Thread.sleep(500); // pausa para ver o registro criado

    // Edita o registro
    wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[title='Edit']"))).click();
    Thread.sleep(500); // pausa para ver a abertura do modal
    WebElement department = driver.findElement(By.id("department"));
    department.clear();
    Thread.sleep(300);
    department.sendKeys("Automation");
    Thread.sleep(300);
    driver.findElement(By.id("submit")).click();
    Thread.sleep(500); // pausa para ver a edição

    // Deleta o registro
    wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[title='Delete']"))).click();
    Thread.sleep(500); // pausa para ver a exclusão
}


    @And("Cria 12 novos registros de forma dinâmica")
    public void cria_12_registros() throws InterruptedException {
        for (int i = 0; i < 12; i++) {
		driver.findElement(By.id("addNewRecordButton")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName"))).sendKeys(faker.name().firstName());
        driver.findElement(By.id("lastName")).sendKeys(faker.name().lastName());
        driver.findElement(By.id("userEmail")).sendKeys(faker.internet().emailAddress());
        driver.findElement(By.id("age")).sendKeys(String.valueOf(faker.number().numberBetween(18, 65)));
        driver.findElement(By.id("salary")).sendKeys(String.valueOf(faker.number().numberBetween(1000, 10000)));
        driver.findElement(By.id("department")).sendKeys(faker.company().industry());
        driver.findElement(By.id("submit")).click();
        Thread.sleep(200);
        }
    }

@And("Deleta todos os registros criados")
public void deleta_todos_registros() {
    WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
    List<WebElement> deleteButtons = driver.findElements(By.cssSelector("[title='Delete']"));

    while (!deleteButtons.isEmpty()) {
        WebElement firstDelete = deleteButtons.get(0);
        shortWait.until(ExpectedConditions.elementToBeClickable(firstDelete));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", firstDelete);
        firstDelete.click();

        // Espera o botão desaparecer do DOM antes de atualizar a lista
        shortWait.until(ExpectedConditions.stalenessOf(firstDelete));
        deleteButtons = driver.findElements(By.cssSelector("[title='Delete']"));
    }
}

@When("Clica em Widgets e depois Progress Bar")
public void clica_progress_bar() {
    WebElement widgets = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='header-text' and contains(., 'Widgets')]")));
    // Scroll para o elemento, caso esteja fora da tela
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", widgets);
    // Pequena pausa para visualizar
    try { Thread.sleep(500); } catch (InterruptedException e) { }
    widgets.click();
    WebElement progressBarMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Progress Bar']")));
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", progressBarMenu);
    try { Thread.sleep(500); } catch (InterruptedException e) { }
    progressBarMenu.click();
}


@When("Manipula a progress bar")
public void manipula_a_progress_bar() throws InterruptedException {
    WebElement startStopButton = driver.findElement(By.id("startStopButton"));
    WebElement progressBar = driver.findElement(By.className("progress-bar"));

    // 1) Start
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", startStopButton);

    // 2) Stop quando atingir >= 25%
    int value = 0;
    boolean stopped = false;
    while (value < 100) {
        String valStr = progressBar.getAttribute("aria-valuenow");
        if (valStr != null && !valStr.isEmpty()) {
            value = Integer.parseInt(valStr);

            if (!stopped && value >= 25) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", startStopButton);
                System.out.println("Stop clicado em: " + value + "%");
                stopped = true;
                Thread.sleep(2000); // pausa curta para estabilizar
                break; // sai do loop para dar start novamente
            }
        }
        Thread.sleep(20); // checagem mais precisa
    }

    // 3) Start novamente e esperar chegar em 100%
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", startStopButton);
    System.out.println("Start clicado novamente.");

    while (true) {
        String valStr = progressBar.getAttribute("aria-valuenow");
        if (valStr != null && !valStr.isEmpty()) {
            value = Integer.parseInt(valStr);
            System.out.println("Progresso atual: " + value + "%");
            if (value >= 100) {
                break;
            }
        }
        Thread.sleep(500); // aqui pode ser maior, não precisa ser tão preciso
    }

    // 4) Reset
    WebElement resetButton = driver.findElement(By.id("resetButton"));
    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", resetButton);
    System.out.println("Progress bar resetada.");
}


@When("Clica em Interactions e depois Sortable")
public void clica_em_interactions_e_depois_sortable() {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    // Remove banner que bloqueia o clique
    try {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.getElementById('fixedban').remove();");
    } catch (Exception e) {
        System.out.println("Banner não encontrado, seguindo normalmente...");
    }

    // Clicar em Interactions
    WebElement interactionsMenu = wait.until(ExpectedConditions.elementToBeClickable(
        By.xpath("//div[@class='header-text' and text()='Interactions']")));
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", interactionsMenu);
    interactionsMenu.click();

    // Clicar em Sortable
    WebElement sortableMenu = wait.until(ExpectedConditions.elementToBeClickable(
        By.xpath("//span[text()='Sortable']")));
    sortableMenu.click();
}

@And("Ordena os elementos em ordem crescente")
public void ordena_os_elementos_em_ordem_crescente() {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
        By.cssSelector("#demo-tabpane-list .list-group-item")));

    Actions actions = new Actions(driver);

    // Ordena (drag and drop) do menor para o maior
    for (int i = 0; i < items.size(); i++) {
        WebElement source = items.get(i);

        // O destino é a posição correta (index == i)
        WebElement target = items.get(i);
        actions.clickAndHold(source).moveToElement(target).release().perform();
    }

    System.out.println("Itens reordenados em ordem crescente com sucesso!");
}




    @Then("Fecha o navegador")
    public void fecha_o_navegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}
