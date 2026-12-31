package bonbonitetec.ui.Perfil;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PerfilPage {


    public static final Target Perfil_Introduccion = Target.the("Mensaje principal").located(By.cssSelector("p.mt-4.my-account-dashboard"));
    public static final Target Perfil_Datos = Target.the("Opción Datos").located(By.cssSelector("nav.my-account-navigation a[href$='/edit-account/']"));
    public static final Target Perfil_ActualizarInfo = Target.the("Opción Actualizar ").located(By.cssSelector("div[class~=\"lg:block\"] > button.update-info-btn"));
    public static Target Pelfil_Correo = Target.the("Campo correo").located(By.name("aux_email"));
    public static Target Pelfil_Genero = Target.the("Lista desplegable de genero").located(By.name("gender"));
    public static Target Buttom_Guardar = Target.the("Botón Guardar").located(By.cssSelector("button.save-info-btn"));

    public static Target Mensaje_Exitoso = Target.the("Mensaje exitoso")
            .located(By.xpath("//span[normalize-space()='Datos personales actualizados correctamente']"));






}
