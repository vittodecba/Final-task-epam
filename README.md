# Final Task - Automated Testing

## 1. Task description

**The layout validation.**

**Focus:** Pages layouts

**Launch URL:** [https://www.saucedemo.com](https://www.saucedemo.com)

### UC-1 Login Page Layout

- Open Login page.
- Verify the page contains: "Username" field, "Password" field, "Login" button and "Swag Labs" text on the top.

### UC-2 Inventory page layout

- Login with standard_user.
  Verify user is redirected to the Inventory page.
- Verify the page contains: "Swag Labs" text on the top of the page, Cart icon, Social networks links of Saucelabs: Twitter (X), Facebook, Linkedin, Sorting dropdown
- Verify the sorting dropdown contains: Name (A to Z), Name (Z to A), Price (low to high), Price (high to low)
- Verify the page contains menu icon at top left corner.
- Click the menu and verify it contains: All Items, About, Logout, Reset App State

### UC-3 Inventory item page layout

- Login with standard_user.
- Verify redirect to Inventory page.
- Click on any inventory item.
- Verify redirected to the item page.
- Verify the page contains: "Swag Labs" text on the top of the page, Image of the product, Name of the product, Short description of the product, Price, "Add to cart" item, "Back to products" link, Cart icon, Menu button: Twitter (X), Facebook, Linkedin.

### Technical Requirements

- **Tool:** Selenium WebDriver
- **Browsers:** Chrome, Firefox (Run in Parallel)
- **Pattern:** Page Object Model (POM)
- **Locators:** CSS Selectors, Xpath
- **Reporting:** Generate an Allure Report (or similar HTML report)
- **Documentation:** Add a README.md explaining how to run tests and generate the report

---

## 2. Ejecución de los tests

Para correr los tests debemos abrir el proyecto desde IntelliJ IDEA. Una vez abierto, nos dirigimos a la pestaña de Maven, desplegamos la sección Lifecycle y ejecutamos primero `clean` y luego `test`, haciendo clic derecho y seleccionando la opción Run.

Los tres casos de prueba se van a ejecutar utilizando las propiedades y configuraciones que se encuentran dentro de `src/test/resources`, en los archivos `UC.properties` y `testng.xml`.

Se van a correr un total de seis tests, tres en Firefox y tres en Chrome, ejecutándose ambos navegadores en paralelo, como se pide en la consigna.

Para realizar la ejecución se recomienda tener instalado Java 17, Chrome y Firefox.

También se pueden ejecutar los tests desde la terminal utilizando el comando:

`mvn clean test`

---

## 3. Generación del reporte

El reporte se va a generar automáticamente al ejecutar los tests desde Maven.

Es un reporte en formato HTML generado por TestNG, siguiendo el método que se explica en el curso.

Una vez finalizada la ejecución de los seis tests, podemos encontrar el reporte en la siguiente dirección:

`target/surefire-reports/index.html`

Para visualizarlo, debemos hacer clic derecho sobre el archivo `index.html` y abrirlo desde el navegador.

Dentro del reporte vamos a poder observar la cantidad de tests ejecutados, cuáles pasaron, cuáles fallaron y el tiempo de ejecución de cada uno.

En la ejecución realizada, los seis tests pasaron correctamente, sin ningún fallo.
