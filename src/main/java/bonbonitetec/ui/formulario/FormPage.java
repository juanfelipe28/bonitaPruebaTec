package bonbonitetec.ui.formulario;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class FormPage {


    public static final Target Buttom_Registrate = Target.the("Botón Registrate").located(By.id("show_register"));
    public static Target Cedula = Target.the("Campo de texto Número de cedula").located(By.id("reg_username"));
    public static Target Nombres = Target.the("Campo nombres").located(By.id("first_name"));
    public static Target Apellidos = Target.the("Campo apellidos").located(By.id("last_name"));
    public static Target Correo = Target.the("Campo correo").located(By.id("reg_email"));
    public static Target Password = Target.the("Campo contraseña").located(By.id("reg_password"));
    public static Target Confirmar_Password = Target.the("Campo confirmar contraseña").located(By.id("reg_password2"));
    public static Target check1 = Target.the("Check quiero recibir información").located(By.id("newsletter_authorization"));
    public static Target check2 = Target.the("Check tratamiento datos personales").located(By.id("privacy_policy_reg"));
    public static Target Buttom_Registrarme = Target.the("Botón Registrarme").
                                                located(By.xpath("//button[@value=\"Registrarse\"]"));

}
