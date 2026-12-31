package bonbonitetec.ui.login;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final Target Aceptar_cookies = Target.the("Aceptar Cookies").located(By.id("cookiescript_accept"));
    public static final Target Login_Documento = Target.the("Lista desplegable Documento").located(By.id("tipo_documento_trigger"));
    public static final Target Login_CC = Target.the("Opción CC").located(By.xpath("//button[@data-value=\"CC\"]"));
    public static final Target Login_CE = Target.the("Opción CE").located(By.xpath("//button[@data-value=\"CE\"]"));
    public static final Target Login_PPT = Target.the("Opción PPT").located(By.xpath("//button[@data-value=\"PPT\"]"));
    public static final Target Login_TI = Target.the("Opción TI").located(By.xpath("//button[@data-value=\"TI\"]"));
    public static final Target Login_Ingresar_Documento = Target.the("Campo para ingresar documento").located(By.id("cedula_input"));
    public static final Target Login_button_Continuar = Target.the("Botón continuar").located(By.id("send-otp"));
    public static final Target Login_opción_Password = Target.the("Botón continuar").located(By.id("change-canal"));
    public static final Target Login_Password = Target.the("Campo continuar").located(By.id("password"));
    public static Target Login_button_Iniciar_sesion = Target.the("Botón iniciar sesión").located(By.name("login"));










}
