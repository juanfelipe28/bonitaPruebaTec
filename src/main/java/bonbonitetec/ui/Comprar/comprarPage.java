package bonbonitetec.ui.Comprar;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class comprarPage {

    public static final Target Menu_Zapatos =
            Target.the("Menú de zapatos")
                    .located(By.xpath("//li[@id='menu-item-10']/a"));

    public static final Target Producto_Zapato =
            Target.the("Zapato en gamuza negro")
                    .located(By.xpath("//a[contains(@href,'/producto/zapato-en-gamuza-negro/')]/img"));

    public static final Target Titulo_Producto =
            Target.the("Título del producto")
                    .located(By.xpath("//h1[contains(@class,'product_title')]"));

    public static Target Talla_Producto(String talla) {
        return Target.the("Talla del producto " + talla)
                .located(By.xpath("//button[@data-attribute_name='attribute_pa_talla' and @data-value='" + talla + "']"));
    }

    public static final Target Anadir_Carrito =
            Target.the("Botón añadir al carrito")
                    .located(By.xpath("//button[contains(@class,'single_add_to_cart_button')]"));

    public static final Target Finalizar_Compra =
            Target.the("Botón finalizar compra")
                    .located(By.xpath("//aside[@id='bb-bolsa']//a[contains(@href,'/finalizar-compra/')]"));




}
