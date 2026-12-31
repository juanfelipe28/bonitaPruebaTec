package bonbonitetec.ui.Comprar;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class formularioComprasPage {

    public static final Target Check_datos_personales =
            Target.the("Checkbox política de privacidad")
                    .located(By.xpath("//label[@for='privacy_policy_reg']"));

    public static final Target Campo_Direccion =
            Target.the("Direccion")
                    .located(By.id("billing_address_1"));

    public static final Target Campo_deparatamento =
            Target.the("Direccion")
                    .located(By.id("select2-billing_state-container"));

    public static final Target Campo_ciudad =
            Target.the("Direccion")
                    .located(By.id("select2-billing_city-container"));

    public static final Target Campo_telefono =
            Target.the("Direccion")
                    .located(By.id("billing_phone"));

    public static final Target Button_Pagar =
            Target.the("Pagar")
                    .located(By.id("place_order"));







}
